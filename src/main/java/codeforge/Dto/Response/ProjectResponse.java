package codeforge.Dto.Response;

import java.time.LocalDateTime;

public class ProjectResponse {

	private int id;
	private String name;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	private int fileCount;

	public ProjectResponse(int id, String name, LocalDateTime createdAt, LocalDateTime updatedAt, int fileCount) {
		this.id = id;
		this.name = name;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.fileCount = fileCount;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public int getFileCount() {
		return fileCount;
	}

	public void setFileCount(int fileCount) {
		this.fileCount = fileCount;
	}
}
