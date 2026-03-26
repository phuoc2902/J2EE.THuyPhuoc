package PKT.J2EE.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import PKT.J2EE.dto.chat.ChatRequest;
import PKT.J2EE.dto.chat.ChatResponse;
import PKT.J2EE.service.GeminiService;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ChatController {
	private final GeminiService geminiService;

	@PostMapping("/message")
	public ResponseEntity<ChatResponse> sendMessage(@Valid @RequestBody ChatRequest request) {
		try {
			String response = geminiService.chat(request.getMessage());
			return ResponseEntity.ok(ChatResponse.builder()
					.response(response)
					.success(true)
					.build());
		} catch (Exception e) {
			return ResponseEntity.ok(ChatResponse.builder()
					.response("Lỗi: " + e.getMessage())
					.success(false)
					.build());
		}
	}
}
