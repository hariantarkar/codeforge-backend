package codeforge.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import codeforge.Entity.CodeFile;


public interface CodeFileRepository extends JpaRepository<CodeFile, Integer> {

	List<CodeFile> findByProjectId(int projectId);

	Optional<CodeFile> findByIdAndProjectId(int id, int projectId);
}
