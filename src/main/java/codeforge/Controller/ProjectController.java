package codeforge.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import codeforge.Dto.Request.ProjectRequest;
import codeforge.Dto.Response.ProjectResponse;
import codeforge.Service.ProjectService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

	@Autowired
	private ProjectService projectService;

	@GetMapping
	public ResponseEntity<List<ProjectResponse>> getAllProjects(Authentication authentication) {
		String username = authentication.getName();
		return ResponseEntity.ok(projectService.getAllProjects(username));
	}

	@GetMapping("/{projectId}")
	public ResponseEntity<ProjectResponse> getProjectById(
			@PathVariable int projectId, Authentication authentication) {
		String username = authentication.getName();
		return ResponseEntity.ok(projectService.getProjectById(projectId, username));
	}

	@PostMapping
	public ResponseEntity<ProjectResponse> createProject(
			@Valid @RequestBody ProjectRequest request, Authentication authentication) {
		String username = authentication.getName();
		return ResponseEntity.ok(projectService.createProject(request, username));
	}

	@PutMapping("/{projectId}")
	public ResponseEntity<ProjectResponse> renameProject(
			@PathVariable int projectId, @Valid @RequestBody ProjectRequest request, Authentication authentication) {
		String username = authentication.getName();
		return ResponseEntity.ok(projectService.renameProject(projectId, request, username));
	}

	@DeleteMapping("/{projectId}")
	public ResponseEntity<String> deleteProject(
			@PathVariable int projectId, Authentication authentication) {
		String username = authentication.getName();
		projectService.deleteProject(projectId, username);
		return ResponseEntity.ok("Project deleted successfully");
	}
}
