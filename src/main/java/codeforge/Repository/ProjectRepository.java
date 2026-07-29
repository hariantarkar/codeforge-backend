package codeforge.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import codeforge.Entity.Project;


public interface ProjectRepository extends JpaRepository<Project, Integer> {

	List<Project> findByOwnerId(int ownerId);

	Optional<Project> findByIdAndOwnerId(int id, int ownerId);
}
