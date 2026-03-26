package PKT.J2EE.dto.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import PKT.J2EE.model.UserRole;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProfileResponse {
	private String id;
	private String username;
	private String email;
	private String phone;
	private String address;
	private UserRole role;
}
