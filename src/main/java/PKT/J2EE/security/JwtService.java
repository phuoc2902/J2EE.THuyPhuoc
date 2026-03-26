package PKT.J2EE.security;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import PKT.J2EE.model.User;
import PKT.J2EE.model.UserRole;

@Service
public class JwtService {
	private final Key key;
	private final long expirationMs;

	public JwtService(
			@Value("${pkt.jwt.secret}") String secret,
			@Value("${pkt.jwt.expiration-ms}") long expirationMs) {
		this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
		this.expirationMs = expirationMs;
	}

	public String generateToken(User user) {
		Date now = new Date();

		Map<String, Object> claims = Map.of(
				"role", user.getRole().name(),
				"uid", user.getId()
		);

		return Jwts.builder()
				.setClaims(claims)
				.setSubject(user.getUsername())
				.setIssuedAt(now)
				.setExpiration(new Date(now.getTime() + expirationMs))
				.signWith(key, SignatureAlgorithm.HS256)
				.compact();
	}

	public boolean validateToken(String token) {
		try {
			parseAllClaims(token);
			return true;
		} catch (Exception ex) {
			return false;
		}
	}

	public String extractUsername(String token) {
		return parseAllClaims(token).getSubject();
	}

	public UserRole extractRole(String token) {
		String role = (String) parseAllClaims(token).get("role");
		return UserRole.valueOf(role);
	}

	private Claims parseAllClaims(String token) {
		return Jwts.parser()
				.setSigningKey(key)
				.build()
				.parseClaimsJws(token)
				.getBody();
	}
}

