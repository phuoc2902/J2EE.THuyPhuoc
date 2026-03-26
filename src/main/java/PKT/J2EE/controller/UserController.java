package PKT.J2EE.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import PKT.J2EE.dto.user.UpdateProfileRequest;
import PKT.J2EE.dto.user.UpdateUserRoleRequest;
import PKT.J2EE.dto.user.UserProfileResponse;
import PKT.J2EE.dto.user.UserResponse;
import PKT.J2EE.service.UserService;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UserController {
	private final UserService userService;

	@GetMapping("/profile")
	public ResponseEntity<UserProfileResponse> getCurrentUserProfile() {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		return ResponseEntity.ok(userService.getUserProfile(username));
	}

	@PutMapping("/profile")
	public ResponseEntity<UserProfileResponse> updateProfile(@Valid @RequestBody UpdateProfileRequest request) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		return ResponseEntity.ok(userService.updateProfile(username, request));
	}

	@GetMapping("/admin/users")
	public ResponseEntity<List<UserResponse>> getAllAdmin() {
		return ResponseEntity.ok(userService.getAllUsers());
	}

	@PutMapping("/admin/users/{id}/role")
	public ResponseEntity<UserResponse> updateUserRole(
			@PathVariable String id,
			@RequestBody UpdateUserRoleRequest request) {
		return ResponseEntity.ok(userService.updateUserRole(id, request.getRole()));
	}

	@DeleteMapping("/admin/users/{id}")
	public ResponseEntity<Void> deleteUser(@PathVariable String id) {
		userService.deleteUser(id);
		return ResponseEntity.noContent().build();
	}
}

