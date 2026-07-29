package codeforge.Service;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import codeforge.Dto.Request.ExecuteRequest;
import codeforge.Dto.Response.ExecutionResponse;
import codeforge.Entity.CodeFile;
import codeforge.Entity.Project;
import codeforge.Entity.User;
import codeforge.Exception.ResourceNotFoundException;
import codeforge.Repository.CodeFileRepository;
import codeforge.Repository.ProjectRepository;
import codeforge.Repository.UserRepository;
import codeforge.Util.TempDirectoryManager;


@Service
public class ExecutionService {

	@Autowired
	private CodeFileRepository codeFileRepository;

	@Autowired
	private ProjectRepository projectRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private TempDirectoryManager tempDirectoryManager;

	// Hard limits — every execution respects these no matter what the code does
	@Value("${execution.timeout.seconds:10}")
	private long timeoutSeconds;

	@Value("${execution.max.heap.mb:128}")
	private int maxHeapMb;

	@Value("${execution.max.output.chars:10000}")
	private int maxOutputChars;

	private User getCurrentUser(String username) {
		return userRepository.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));
	}

	private CodeFile getOwnedFile(int projectId, int fileId, String username) {
		User user = getCurrentUser(username);

		Project project = projectRepository.findByIdAndOwnerId(projectId, user.getId())
				.orElseThrow(() -> new ResourceNotFoundException("Project not found"));

		return codeFileRepository.findByIdAndProjectId(fileId, projectId)
				.orElseThrow(() -> new ResourceNotFoundException("File not found"));
	}

	// Extracts the public class name from the code, since javac requires the
	// file name to match the public class name exactly
	private String extractPublicClassName(String code) {
		Pattern pattern = Pattern.compile("public\\s+class\\s+([A-Za-z_][A-Za-z0-9_]*)");
		Matcher matcher = pattern.matcher(code);
		if (matcher.find()) {
			return matcher.group(1);
		}
		throw new RuntimeException("No public class found in the code");
	}

	public ExecutionResponse execute(int projectId, int fileId, ExecuteRequest request, String username) {

		CodeFile file = getOwnedFile(projectId, fileId, username);
		String code = file.getContent();

		if (code == null || code.isBlank()) {
			throw new RuntimeException("Cannot execute empty file");
		}

		Path executionDir = null;
		long startTime = System.currentTimeMillis();

		try {
			executionDir = tempDirectoryManager.createExecutionDir();

			String className = extractPublicClassName(code);
			Path sourceFile = executionDir.resolve(className + ".java");
			Files.writeString(sourceFile, code, StandardCharsets.UTF_8);

			// Step 1: Compile
			ProcessResult compileResult = runProcess(
					new String[] { "javac", sourceFile.toAbsolutePath().toString() },
					executionDir, null, timeoutSeconds);

			if (compileResult.exitCode != 0) {
				return new ExecutionResponse(
						"", compileResult.stderr, compileResult.exitCode,
						System.currentTimeMillis() - startTime, compileResult.timedOut, false);
			}

			// Step 2: Run
			ProcessResult runResult = runProcess(
					new String[] {
							"java",
							"-Xmx" + maxHeapMb + "m",
							"-cp", executionDir.toAbsolutePath().toString(),
							className
					},
					executionDir, request.getInput(), timeoutSeconds);

			return new ExecutionResponse(
					truncate(runResult.stdout),
					truncate(runResult.stderr),
					runResult.exitCode,
					System.currentTimeMillis() - startTime,
					runResult.timedOut,
					true);

		} catch (IOException e) {
			throw new RuntimeException("Execution failed: " + e.getMessage());
		} finally {
			// Always clean up, even if execution failed or timed out
			tempDirectoryManager.cleanup(executionDir);
		}
	}

	private String truncate(String output) {
		if (output == null) return "";
		if (output.length() > maxOutputChars) {
			return output.substring(0, maxOutputChars) + "\n...(output truncated)";
		}
		return output;
	}

	// Runs a process with a hard timeout, forcibly killing it if it overruns
	private ProcessResult runProcess(String[] command, Path workingDir, String input, long timeoutSeconds)
			throws IOException {

		ProcessBuilder pb = new ProcessBuilder(command);
		pb.directory(workingDir.toFile());
		pb.redirectErrorStream(false);

		Process process = pb.start();

		if (input != null && !input.isBlank()) {
			try (OutputStream os = process.getOutputStream()) {
				os.write(input.getBytes(StandardCharsets.UTF_8));
				os.flush();
			}
		} else {
			process.getOutputStream().close();
		}

		boolean finished;
		try {
			finished = process.waitFor(timeoutSeconds, TimeUnit.SECONDS);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			process.destroyForcibly();
			throw new RuntimeException("Execution interrupted");
		}

		if (!finished) {
			// Timeout hit — forcibly kill the process, do not let it linger
			process.destroyForcibly();
			return new ProcessResult("", "Execution timed out after " + timeoutSeconds + " seconds", -1, true);
		}

		String stdout = readStream(process.getInputStream());
		String stderr = readStream(process.getErrorStream());
		int exitCode = process.exitValue();

		return new ProcessResult(stdout, stderr, exitCode, false);
	}

	private String readStream(InputStream stream) throws IOException {
		return new String(stream.readAllBytes(), StandardCharsets.UTF_8);
	}

	// Small internal holder — not exposed outside this service
	private static class ProcessResult {
		String stdout;
		String stderr;
		int exitCode;
		boolean timedOut;

		ProcessResult(String stdout, String stderr, int exitCode, boolean timedOut) {
			this.stdout = stdout;
			this.stderr = stderr;
			this.exitCode = exitCode;
			this.timedOut = timedOut;
		}
	}
}
