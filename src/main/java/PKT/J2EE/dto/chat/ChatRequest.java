package PKT.J2EE.dto.chat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChatRequest {
	private String message;
	private String sessionId; // Optional: for multi-user sessions. If null, uses "default-session"
}

