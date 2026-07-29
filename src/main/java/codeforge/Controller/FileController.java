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

import codeforge.Dto.Request.FileRequest;
import codeforge.Dto.Response.FileResponse;
import codeforge.Service.FileService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/projects/{projectId}/files")
public class FileController {

	@Autowired
	private FileService fileService;

	@GetMapping
	public ResponseEntity<List<FileResponse>> getAllFiles(
			@PathVariable int projectId, Authentication authentication) {
		String username = authentication.getName();
		return ResponseEntity.ok(fileService.getAllFiles(projectId, username));
	}

	@GetMapping("/{fileId}")
	public ResponseEntity<FileResponse> getFileById(
			@PathVariable int projectId, @PathVariable int fileId, Authentication authentication) {
		String username = authentication.getName();
		return ResponseEntity.ok(fileService.getFileById(projectId, fileId, username));
	}

	@PostMapping
	public ResponseEntity<FileResponse> createFile(
			@PathVariable int projectId, @Valid @RequestBody FileRequest request, Authentication authentication) {
		String username = authentication.getName();
		return ResponseEntity.ok(fileService.createFile(projectId, request, username));
	}

	@PutMapping("/{fileId}/rename")
	public ResponseEntity<FileResponse> renameFile(
			@PathVariable int projectId, @PathVariable int fileId,
			@Valid @RequestBody FileRequest request, Authentication authentication) {
		String username = authentication.getName();
		return ResponseEntity.ok(fileService.renameFile(projectId, fileId, request, username));
	}

	@PutMapping("/{fileId}/save")
	public ResponseEntity<FileResponse> saveContent(
			@PathVariable int projectId, @PathVariable int fileId,
			@RequestBody FileRequest request, Authentication authentication) {
		String username = authentication.getName();
		return ResponseEntity.ok(fileService.saveContent(projectId, fileId, request, username));
	}

	@DeleteMapping("/{fileId}")
	public ResponseEntity<String> deleteFile(
			@PathVariable int projectId, @PathVariable int fileId, Authentication authentication) {
		String username = authentication.getName();
		fileService.deleteFile(projectId, fileId, username);
		return ResponseEntity.ok("File deleted successfully");
	}
}
