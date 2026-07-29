package codeforge.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import codeforge.Dto.Request.FileRequest;
import codeforge.Dto.Response.FileResponse;
import codeforge.Entity.CodeFile;
import codeforge.Entity.Project;
import codeforge.Entity.User;
import codeforge.Exception.ResourceNotFoundException;
import codeforge.Repository.CodeFileRepository;
import codeforge.Repository.ProjectRepository;
import codeforge.Repository.UserRepository;


@Service
public class FileService {

	@Autowired
	private CodeFileRepository codeFileRepository;

	@Autowired
	private ProjectRepository projectRepository;

	@Autowired
	private UserRepository userRepository;

	private User getCurrentUser(String username) {
		return userRepository.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));
	}

	// Confirms the project exists AND belongs to the logged-in user before
	// letting any file operation on it proceed
	private Project getOwnedProject(int projectId, String username) {
		User user = getCurrentUser(username);

		return projectRepository.findByIdAndOwnerId(projectId, user.getId())
				.orElseThrow(() -> new ResourceNotFoundException("Project not found"));
	}

	private FileResponse toResponse(CodeFile file) {
		return new FileResponse(
				file.getId(),
				file.getFileName(),
				file.getContent(),
				file.getCreatedAt(),
				file.getUpdatedAt());
	}

	public List<FileResponse> getAllFiles(int projectId, String username) {
		getOwnedProject(projectId, username);

		return codeFileRepository.findByProjectId(projectId)
				.stream()
				.map(this::toResponse)
				.toList();
	}

	public FileResponse getFileById(int projectId, int fileId, String username) {
		getOwnedProject(projectId, username);

		CodeFile file = codeFileRepository.findByIdAndProjectId(fileId, projectId)
				.orElseThrow(() -> new ResourceNotFoundException("File not found"));

		return toResponse(file);
	}

	public FileResponse createFile(int projectId, FileRequest request, String username) {
		Project project = getOwnedProject(projectId, username);

		CodeFile file = new CodeFile();
		file.setFileName(request.getFileName());
		file.setContent(request.getContent() != null ? request.getContent() : "");
		file.setProject(project);

		CodeFile saved = codeFileRepository.save(file);

		return toResponse(saved);
	}

	public FileResponse renameFile(int projectId, int fileId, FileRequest request, String username) {
		getOwnedProject(projectId, username);

		CodeFile file = codeFileRepository.findByIdAndProjectId(fileId, projectId)
				.orElseThrow(() -> new ResourceNotFoundException("File not found"));

		file.setFileName(request.getFileName());
		CodeFile updated = codeFileRepository.save(file);

		return toResponse(updated);
	}

	public FileResponse saveContent(int projectId, int fileId, FileRequest request, String username) {
		getOwnedProject(projectId, username);

		CodeFile file = codeFileRepository.findByIdAndProjectId(fileId, projectId)
				.orElseThrow(() -> new ResourceNotFoundException("File not found"));

		file.setContent(request.getContent());
		CodeFile updated = codeFileRepository.save(file);

		return toResponse(updated);
	}

	public void deleteFile(int projectId, int fileId, String username) {
		getOwnedProject(projectId, username);

		CodeFile file = codeFileRepository.findByIdAndProjectId(fileId, projectId)
				.orElseThrow(() -> new ResourceNotFoundException("File not found"));

		codeFileRepository.delete(file);
	}
	
}
