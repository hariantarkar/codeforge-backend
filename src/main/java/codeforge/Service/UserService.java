package codeforge.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import codeforge.Dto.Request.UpdateProfileRequest;
import codeforge.Dto.Response.UserProfileResponse;
import codeforge.Entity.User;
import codeforge.Exception.ResourceNotFoundException;
import codeforge.Repository.ProjectRepository;
import codeforge.Repository.UserRepository;


@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private ProjectRepository projectRepository;

	private User getCurrentUser(String email) {
		return userRepository.findByEmail(email)
				.orElseThrow(() -> new ResourceNotFoundException("User not found: " + email));
	}

	public UserProfileResponse getProfile(String username) {
		User user = getCurrentUser(username);

		int totalProjects = projectRepository.findByOwnerId(user.getId()).size();

		return new UserProfileResponse(
				user.getId(),
				user.getUsername(),
				user.getEmail(),
				user.getRole().name(),
				user.getCreatedAt(),
				totalProjects);
	}

	public UserProfileResponse updateProfile(UpdateProfileRequest request, String username) {
		User user = getCurrentUser(username);

		if (!user.getEmail().equals(request.getEmail())
				&& userRepository.findByEmail(request.getEmail()).isPresent()) {
			throw new RuntimeException("Email already in use");
		}

		user.setEmail(request.getEmail());
		User updated = userRepository.save(user);

		int totalProjects = projectRepository.findByOwnerId(updated.getId()).size();

		return new UserProfileResponse(
				updated.getId(),
				updated.getUsername(),
				updated.getEmail(),
				updated.getRole().name(),
				updated.getCreatedAt(),
				totalProjects);
	}
}
