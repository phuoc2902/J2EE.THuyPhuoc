package PKT.J2EE.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import PKT.J2EE.dto.user.UpdateProfileRequest;
import PKT.J2EE.dto.user.UserProfileResponse;
import PKT.J2EE.dto.user.UserResponse;
import PKT.J2EE.exception.ResourceNotFoundException;
import PKT.J2EE.model.User;
import PKT.J2EE.model.UserRole;
import PKT.J2EE.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class UserService {
	private final UserRepository userRepository;

	public UserProfileResponse getUserProfile(String username) {
		User user = userRepository.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("User không tồn tại"));
		return toProfileResponse(user);
	}

	public UserProfileResponse updateProfile(String username, UpdateProfileRequest request) {
		User user = userRepository.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("User không tồn tại"));
		user.setEmail(request.getEmail());
		user.setPhone(request.getPhone());
		user.setAddress(request.getAddress());
		User updatedUser = userRepository.save(user);
		return toProfileResponse(updatedUser);
	}

	public List<UserResponse> getAllUsers() {
		return userRepository.findAll().stream()
				.map(this::toResponse)
				.toList();
	}

	public UserResponse updateUserRole(String id, UserRole role) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User không tồn tại"));
		user.setRole(role);
		User updatedUser = userRepository.save(user);
		return toResponse(updatedUser);
	}

	public void deleteUser(String id) {
		if (!userRepository.existsById(id)) {
			throw new ResourceNotFoundException("User không tồn tại");
		}
		userRepository.deleteById(id);
	}

	private UserProfileResponse toProfileResponse(User user) {
		return UserProfileResponse.builder()
				.id(user.getId())
				.username(user.getUsername())
				.email(user.getEmail())
				.phone(user.getPhone())
				.address(user.getAddress())
				.role(user.getRole())
				.build();
	}

	private UserResponse toResponse(User user) {
		return UserResponse.builder()
				.id(user.getId())
				.username(user.getUsername())
				.role(user.getRole())
				.build();
	}
}

