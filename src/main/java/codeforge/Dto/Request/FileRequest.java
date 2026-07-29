package codeforge.Dto.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class FileRequest {

	@NotBlank(message = "File name is required")
	@Pattern(
			regexp = "^[A-Za-z][A-Za-z0-9_]*\\.java$",
			message = "File name must be a valid Java file name, e.g. Main.java"
	)
	private String fileName;

	private String content;

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}
}
