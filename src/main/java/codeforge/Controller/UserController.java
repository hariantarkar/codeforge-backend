package codeforge.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import codeforge.Dto.Request.UpdateProfileRequest;
import codeforge.Dto.Response.UserProfileResponse;
import codeforge.Service.UserService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

	@Autowired
	private UserService userService;

	@GetMapping("/me")
	public ResponseEntity<UserProfileResponse> getProfile(Authentication authentication) {
		String username = authentication.getName();
		return ResponseEntity.ok(userService.getProfile(username));
	}

	@PutMapping("/me")
	public ResponseEntity<UserProfileResponse> updateProfile(
			@Valid @RequestBody UpdateProfileRequest request, Authentication authentication) {
		String username = authentication.getName();
		return ResponseEntity.ok(userService.updateProfile(request, username));
	}
}
