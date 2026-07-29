package codeforge.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import codeforge.Entity.User;



public interface UserRepository extends JpaRepository<User, Integer> {

	Optional<User> findByUsername(String username);

	Optional<User> findByEmail(String email);

	boolean existsByUsername(String username);

	boolean existsByEmail(String email);
}
