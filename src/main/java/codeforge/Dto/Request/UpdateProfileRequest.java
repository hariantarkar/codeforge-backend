package codeforge.Dto.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class UpdateProfileRequest {

	@NotBlank(message = "Email is required")
	@Pattern(
			regexp = "^[A-Za-z0-9]+[A-Za-z0-9._%+-]*@[A-Za-z0-9-]+\\.[A-Za-z]{2,3}$",
			message = "Enter a valid email address"
	)
	@Email(message = "Please enter a valid email address")
	private String email;

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}
