package codeforge.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import codeforge.Dto.Request.ExecuteRequest;
import codeforge.Dto.Response.ExecutionResponse;
import codeforge.Service.ExecutionService;


@RestController
@RequestMapping("/api/projects/{projectId}/files/{fileId}/execute")
public class ExecutionController {

	@Autowired
	private ExecutionService executionService;

	@PostMapping
	public ResponseEntity<ExecutionResponse> execute(
			@PathVariable int projectId,
			@PathVariable int fileId,
			@RequestBody(required = false) ExecuteRequest request,
			Authentication authentication) {

		String username = authentication.getName();
		ExecuteRequest safeRequest = request != null ? request : new ExecuteRequest();

		return ResponseEntity.ok(executionService.execute(projectId, fileId, safeRequest, username));
	}
}
