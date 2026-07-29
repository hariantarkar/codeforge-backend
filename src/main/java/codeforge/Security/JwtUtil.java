package codeforge.Security;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	@Value("${jwt.secret}")
	private String secret;

	@Value("${jwt.expiration}")
	private long expiration;

	private java.security.Key key;

	private java.security.Key getKey() {
		if (key == null) {
			key = Keys.hmacShaKeyFor(secret.getBytes());
		}
		return key;
	}

	public String generateToken(String username, String role) {
		System.out.println("Generating token for = " + username);
		return Jwts.builder()
				.setSubject(username)
				.claim("role", role)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + expiration))
				.signWith(getKey())
				.compact();
	}

	public long getExpiration() {
		return expiration;
	}

	public String getRole(String token) {

		String newToken = token.substring(7);

		Claims claims = Jwts.parserBuilder()
				.setSigningKey(getKey())
				.build()
				.parseClaimsJws(newToken)
				.getBody();

		return claims.get("role", String.class);
	}

	public String verifyToken(String token) {

		if (token == null || !token.startsWith("Bearer ")) {
			throw new RuntimeException("Invalid token");
		}

		String newToken = token.substring(7);

		try {

			Claims claim = Jwts.parserBuilder().setSigningKey(getKey()).build().parseClaimsJws(newToken).getBody();

			System.out.println("Username = " + claim.getSubject());

			return claim.getSubject();

		} catch (io.jsonwebtoken.ExpiredJwtException e) {

			throw new RuntimeException("Token expired");

		} catch (Exception e) {

			throw new RuntimeException("Invalid token");

		}
	}
}