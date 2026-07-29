package codeforge.Service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import codeforge.Dto.Request.ProjectRequest;
import codeforge.Dto.Response.ProjectResponse;
import codeforge.Entity.Project;
import codeforge.Entity.User;
import codeforge.Exception.ResourceNotFoundException;
import codeforge.Repository.CodeFileRepository;
import codeforge.Repository.ProjectRepository;
import codeforge.Repository.UserRepository;


@Service
public class ProjectService {

	@Autowired
	private ProjectRepository projectRepository;

	@Autowired
	private CodeFileRepository codeFileRepository;

	@Autowired
	private UserRepository userRepository;

	// Resolves the logged-in username (set by JwtAuthFilter) to the actual User entity
	private User getCurrentUser(String username) {
		return userRepository.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));
	}

	private ProjectResponse toResponse(Project project) {
		int fileCount = codeFileRepository.findByProjectId(project.getId()).size();
		return new ProjectResponse(
				project.getId(),
				project.getName(),
				project.getCreatedAt(),
				project.getUpdatedAt(),
				fileCount);
	}

	public List<ProjectResponse> getAllProjects(String username) {
		User user = getCurrentUser(username);

		return projectRepository.findByOwnerId(user.getId())
				.stream()
				.map(this::toResponse)
				.toList();
	}

	public ProjectResponse getProjectById(int projectId, String username) {
		User user = getCurrentUser(username);

		Project project = projectRepository.findByIdAndOwnerId(projectId, user.getId())
				.orElseThrow(() -> new ResourceNotFoundException("Project not found"));

		return toResponse(project);
	}

	public ProjectResponse createProject(ProjectRequest request, String username) {
		User user = getCurrentUser(username);

		Project project = new Project();
		project.setName(request.getName());
		project.setOwner(user);

		Project saved = projectRepository.save(project);

		return toResponse(saved);
	}

	public ProjectResponse renameProject(int projectId, ProjectRequest request, String username) {
		User user = getCurrentUser(username);

		Project project = projectRepository.findByIdAndOwnerId(projectId, user.getId())
				.orElseThrow(() -> new ResourceNotFoundException("Project not found"));

		project.setName(request.getName());
		Project updated = projectRepository.save(project);

		return toResponse(updated);
	}

	public void deleteProject(int projectId, String username) {
		User user = getCurrentUser(username);

		Project project = projectRepository.findByIdAndOwnerId(projectId, user.getId())
				.orElseThrow(() -> new ResourceNotFoundException("Project not found"));

		projectRepository.delete(project);
	}
}
