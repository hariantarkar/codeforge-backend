package codeforge.Dto.Response;

import java.time.LocalDateTime;

public class FileResponse {

	private int id;
	private String fileName;
	private String content;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;

	public FileResponse(int id, String fileName, String content, LocalDateTime createdAt, LocalDateTime updatedAt) {
		this.id = id;
		this.fileName = fileName;
		this.content = content;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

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

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
}
