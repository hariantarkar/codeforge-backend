package codeforge.Dto.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegisterRequest {
	
	
	@NotBlank(message = "Username is required")
	@Pattern(
			regexp = "^[A-Za-z0-9_ ]{3,30}$",
			message = "Username must be 3-30 characters, letters/numbers/underscore/space only"
	)
	private String username;

	@NotBlank(message = "Email is required")
	@Pattern(
			regexp = "^[A-Za-z0-9]+[A-Za-z0-9._%+-]*@[A-Za-z0-9-]+\\.[A-Za-z]{2,3}$",
			message = "Enter a valid email address"
	)
	@Email(message = "Please enter a valid email address")
	private String email;

	@NotBlank(message = "Password is required")
	@Size(min = 6, max = 20, message = "Password must be between 6 and 20 characters")
	private String password;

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

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}