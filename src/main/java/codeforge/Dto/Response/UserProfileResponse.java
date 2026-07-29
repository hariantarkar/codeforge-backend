package codeforge.Dto.Response;


import java.time.LocalDateTime;

public class UserProfileResponse {

	private int id;
	private String username;
	private String email;
	private String role;
	private LocalDateTime createdAt;
	private int totalProjects;

	public UserProfileResponse(int id, String username, String email, String role,
			LocalDateTime createdAt, int totalProjects) {
		this.id = id;
		this.username = username;
		this.email = email;
		this.role = role;
		this.createdAt = createdAt;
		this.totalProjects = totalProjects;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public int getTotalProjects() {
		return totalProjects;
	}

	public void setTotalProjects(int totalProjects) {
		this.totalProjects = totalProjects;
	}
}
