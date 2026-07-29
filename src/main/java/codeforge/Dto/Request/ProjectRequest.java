package codeforge.Dto.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ProjectRequest {

	@NotBlank(message = "Project name is required")
	@Size(min = 2, max = 50, message = "Project name must be between 2 and 50 characters")
	private String name;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}
