package codeforge.Dto.Response;

public class ExecutionResponse {

	private String stdout;
	private String stderr;
	private int exitCode;
	private long executionTimeMs;
	private boolean timedOut;
	private boolean compiledSuccessfully;

	public ExecutionResponse(String stdout, String stderr, int exitCode,
			long executionTimeMs, boolean timedOut, boolean compiledSuccessfully) {
		this.stdout = stdout;
		this.stderr = stderr;
		this.exitCode = exitCode;
		this.executionTimeMs = executionTimeMs;
		this.timedOut = timedOut;
		this.compiledSuccessfully = compiledSuccessfully;
	}

	public String getStdout() {
		return stdout;
	}

	public void setStdout(String stdout) {
		this.stdout = stdout;
	}

	public String getStderr() {
		return stderr;
	}

	public void setStderr(String stderr) {
		this.stderr = stderr;
	}

	public int getExitCode() {
		return exitCode;
	}

	public void setExitCode(int exitCode) {
		this.exitCode = exitCode;
	}

	public long getExecutionTimeMs() {
		return executionTimeMs;
	}

	public void setExecutionTimeMs(long executionTimeMs) {
		this.executionTimeMs = executionTimeMs;
	}

	public boolean isTimedOut() {
		return timedOut;
	}

	public void setTimedOut(boolean timedOut) {
		this.timedOut = timedOut;
	}

	public boolean isCompiledSuccessfully() {
		return compiledSuccessfully;
	}

	public void setCompiledSuccessfully(boolean compiledSuccessfully) {
		this.compiledSuccessfully = compiledSuccessfully;
	}
}
