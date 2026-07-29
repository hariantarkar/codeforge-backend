package codeforge.Util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.UUID;

import org.springframework.stereotype.Component;

@Component
public class TempDirectoryManager {

	// Creates a unique temp folder per execution so concurrent users never collide
	public Path createExecutionDir() throws IOException {
		String folderName = "codeforge-exec-" + UUID.randomUUID();
		Path tempDir = Files.createTempDirectory(folderName);
		return tempDir;
	}

	// Deletes the temp folder and everything inside it after execution finishes
	public void cleanup(Path dir) {
		try {
			if (dir != null && Files.exists(dir)) {
				Files.walk(dir)
						.sorted(Comparator.reverseOrder())
						.forEach(path -> {
							try {
								Files.delete(path);
							} catch (IOException e) {
								System.err.println("Failed to delete: " + path + " - " + e.getMessage());
							}
						});
			}
		} catch (IOException e) {
			System.err.println("Cleanup failed for dir: " + dir + " - " + e.getMessage());
		}
	}
}
