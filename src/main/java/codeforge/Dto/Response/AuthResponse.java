package codeforge.Dto.Response;

public class AuthResponse {

	private String message;
	private String token;
	private String username;
	private String role;
	private long expiresIn;

	public AuthResponse(String message, String token, String username, String role, long expiresIn) {
		this.message = message;
		this.token = token;
		this.username = username;
		this.role = role;
		this.expiresIn = expiresIn;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public long getExpiresIn() {
		return expiresIn;
	}

	public void setExpiresIn(long expiresIn) {
		this.expiresIn = expiresIn;
	}
}
