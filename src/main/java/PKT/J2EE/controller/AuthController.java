package PKT.J2EE.controller;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import PKT.J2EE.dto.auth.JwtResponse;
import PKT.J2EE.dto.auth.LoginRequest;
import PKT.J2EE.dto.auth.RegisterRequest;
import PKT.J2EE.dto.user.UserResponse;
import PKT.J2EE.model.User;
import PKT.J2EE.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
	private final AuthService authService;

	@PostMapping("/register")
	public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
		User user = authService.register(request);
		return ResponseEntity.ok(UserResponse.builder()
				.id(user.getId())
				.username(user.getUsername())
				.role(user.getRole())
				.build());
	}

	@PostMapping("/login")
	public ResponseEntity<JwtResponse> login(@Valid @RequestBody LoginRequest request) {
		return ResponseEntity.ok(authService.login(request));
	}
}

