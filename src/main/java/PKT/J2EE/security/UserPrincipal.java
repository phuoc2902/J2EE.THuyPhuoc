package PKT.J2EE.security;

import java.util.Collection;
import java.util.List;

import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import PKT.J2EE.model.User;
import PKT.J2EE.model.UserRole;

@Getter
public class UserPrincipal implements UserDetails {
	private static final long serialVersionUID = 1L;

	private final String id;
	private final String username;
	private final String password;
	private final UserRole role;

	private UserPrincipal(String id, String username, String password, UserRole role) {
		this.id = id;
		this.username = username;
		this.password = password;
		this.role = role;
	}

	public static UserPrincipal from(User user) {
		return new UserPrincipal(user.getId(), user.getUsername(), user.getPassword(), user.getRole());
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return List.of(toAuthority(role));
	}

	private static GrantedAuthority toAuthority(UserRole role) {
		// Spring Security convention: ROLE_ + roleName
		return new SimpleGrantedAuthority("ROLE_" + role.name());
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}
}

