package codeforge.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import codeforge.Dto.Request.LoginRequest;
import codeforge.Dto.Request.RegisterRequest;
import codeforge.Dto.Response.AuthResponse;
import codeforge.Entity.Role;
import codeforge.Entity.User;
import codeforge.Repository.UserRepository;
import codeforge.Security.JwtUtil;


@Service
public class AuthService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtUtil jwtUtil;

	public String register(RegisterRequest request) {

		if (userRepository.existsByUsername(request.getUsername())) {
			throw new RuntimeException("Username already taken");
		}

		if (userRepository.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Email already registered");
		}

		User user = new User();
		user.setUsername(request.getUsername());
		user.setEmail(request.getEmail());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setRole(Role.USER);

		User saved = userRepository.save(user);

		return saved != null ? "User registered successfully" : "Something went wrong";
	}

	public AuthResponse login(LoginRequest request) {

		User user = userRepository.findByUsername(request.getUsername())
				.orElseThrow(() -> new RuntimeException("User not found"));

		try {
			authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(
							request.getUsername(),
							request.getPassword()));

		} catch (BadCredentialsException e) {
			throw new RuntimeException("Invalid username or password");
		}

		String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name());

		return new AuthResponse(
				"Login successful",
				token,
				user.getUsername(),
				user.getRole().name(),
				jwtUtil.getExpiration());
	}
}
