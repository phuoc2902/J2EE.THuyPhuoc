package PKT.J2EE.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import PKT.J2EE.dto.auth.JwtResponse;
import PKT.J2EE.dto.auth.LoginRequest;
import PKT.J2EE.dto.auth.RegisterRequest;
import PKT.J2EE.exception.BadRequestException;
import PKT.J2EE.model.User;
import PKT.J2EE.model.UserRole;
import PKT.J2EE.repository.UserRepository;
import PKT.J2EE.security.JwtService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;

	public User register(RegisterRequest request) {
		if (userRepository.findByUsername(request.getUsername()).isPresent()) {
			throw new BadRequestException("Username already exists");
		}

		User user = User.builder()
				.username(request.getUsername())
				.password(passwordEncoder.encode(request.getPassword()))
				.role(UserRole.USER)
				.build();

		return userRepository.save(user);
	}

	public JwtResponse login(LoginRequest request) {
		User user = userRepository.findByUsername(request.getUsername())
				.orElseThrow(() -> new BadRequestException("Invalid username or password"));

		if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
			throw new BadRequestException("Invalid username or password");
		}

		return JwtResponse.builder()
				.token(jwtService.generateToken(user))
				.build();
	}
}

