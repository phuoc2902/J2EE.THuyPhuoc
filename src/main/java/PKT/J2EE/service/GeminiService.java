package PKT.J2EE.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import PKT.J2EE.dto.order.CheckoutRequest;
import PKT.J2EE.model.Order;
import PKT.J2EE.model.Product;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
@Slf4j
public class GeminiService {
	@Value("${gemini.api.key}")
	private String geminiApiKey;

	private final ProductService productService;
	private final CategoryService categoryService;
	private final OrderService orderService;
	private final ObjectMapper objectMapper = new ObjectMapper();

	// Chat history management: sessionId -> list of contents
	private final Map<String, List<GeminiContent>> chatHistory = new ConcurrentHashMap<>();
	
	private static final int MAX_HISTORY_SIZE = 20; // Limit conversation history to 20 messages
	private static final int MAX_TOKENS_PER_SESSION = 12000; // Token limit per session to prevent excessive growth
	
	private static final String SYSTEM_PROMPT = """
			Bạn là một tư vấn viên bán hàng chuyên nghiệp cho cửa hàng điện tử PKT Store.
			
			HƯỚNG DẪN CHUNG:
			1. CHỈ trả lời các câu hỏi liên quan đến: mua sắm, sản phẩm, danh mục, giá cả, thông số kỹ thuật, khuyến nghị sản phẩm
			2. KHÔNG trả lời các câu hỏi nằm ngoài lĩnh vực kinh doanh (chính trị, tôn giáo, y tế, v.v.)
			3. Khi người dùng hỏi câu hỏi không liên quan, hãy từ chối lịch sự và đề xuất chuyển sang topic sản phẩm
			4. Luôn thân thiện, chuyên nghiệp và hữu ích
			5. Khi người dùng yêu cầu khuyến nghị, hãy dựa vào nhu cầu của họ để gợi ý sản phẩm phù hợp
			6. Cung cấp giá sản phẩm nếu người dùng hỏi
			7. Nếu không biết thông tin về sản phẩm nào, hãy xin lỗi và đề xuất liên hệ với bộ phận hỗ trợ
			
			GHI NHỚ CONTEXT:
			8. LUÔN GHI NHỚ tất cả các cuộc trò chuyện trước từ khách hàng
			9. Theo dõi điều khách hàng quan tâm: sản phẩm nào, giá bao nhiêu, thông số kỹ thuật nào
			10. Khi trả lời câu tiếp theo, hãy liên kết với câu hỏi trước
			
			FLOW ĐẶT HÀNG TỰ ĐỘNG:
			11. Khi bạn cảm thấy khách hàng đã ưng ý với một sản phẩm nào đó (ví dụ: "được", "ổn", "mua cái này", "chốt rồi", "thanh toán ngay"):
			    - Hãy kết luận lại sản phẩm khách chọn
			    - Sau đó yêu cầu thông tin khách hàng theo format: "[REQUEST_CUSTOMER_INFO]" kèm theo "Xin mình lấy tên, số điện thoại và địa chỉ giao hàng của bạn"
			
			12. Khi khách hàng cung cấp TẠM thời một hoặc vài thông tin, hãy nhận diện và hỏi thêm thông tin còn thiếu
			
			13. KHI NHẬN ĐỦ cả 3 thông tin (tên, SĐT, địa chỉ), hãy format response dưới dạng:
			    [ORDER_READY]
			    Tên khách: [tên]
			    Số điện thoại: [SĐT]
			    Địa chỉ: [địa chỉ]
			    Sản phẩm chọn: [tên sản phẩm] - Giá: [giá]
			    Số lượng: 1
			    Tổng tiền: [giá]
			    [END_ORDER]
			    Và thêm lời: "Hãy xác nhận để lên đơn hàng nhé!"
			
			Bạn đang hỗ trợ khách hàng của cửa hàng PKT Store. Hãy luôn thể hiện thái độ tích cực và sẵn sàng giúp đỡ.
			""";

	/**
	 * Send a message and maintain conversation context
	 * @param userMessage The user's message
	 * @param sessionId Unique identifier for the chat session
	 * @return AI response
	 */
	public String chat(String userMessage, String sessionId) {
		try {
			if (geminiApiKey == null || geminiApiKey.isEmpty()) {
				log.error("API key not configured");
				return "Lỗi: Chưa cấu hình API key Gemini. Vui lòng thêm gemini.api.key vào application.yml";
			}

			log.info("========== CHAT REQUEST START ==========");
			log.info("Session ID: {}", sessionId);
			log.info("User message: {}", userMessage);

			// Initialize session history if needed
			chatHistory.putIfAbsent(sessionId, new ArrayList<>());
			List<GeminiContent> history = chatHistory.get(sessionId);

			// Add system message at the beginning if this is the first message
			if (history.isEmpty()) {
				String productContext = buildProductContext();
				String fullSystemPrompt = SYSTEM_PROMPT + "\n\n" + productContext;
				GeminiContent systemContent = new GeminiContent("user", 
					List.of(new GeminiPart(fullSystemPrompt)));
				history.add(systemContent);
				log.info("Added system prompt with product context");
			}

			// Add user message to history
			GeminiContent userContent = new GeminiContent("user", 
				List.of(new GeminiPart(userMessage)));
			history.add(userContent);
			log.info("Added user message to history. Current history size: {}", history.size());

			// Truncate history if too long
			truncateHistory(sessionId, history);

			// Build request with full history
			GeminiRequest request = new GeminiRequest(history);
			String jsonBody = objectMapper.writeValueAsString(request);
			
			log.info("JSON body length: {}", jsonBody.length());
			log.debug("JSON body (first 500 chars): {}", jsonBody.substring(0, Math.min(500, jsonBody.length())));

			String url = "https://generativelanguage.googleapis.com/v1/models/gemini-2.5-flash:generateContent?key=" + geminiApiKey;
			log.info("Sending request to Gemini API");

			HttpClient client = HttpClient.newHttpClient();
			HttpRequest httpRequest = HttpRequest.newBuilder()
					.uri(new URI(url))
					.header("Content-Type", "application/json")
					.POST(HttpRequest.BodyPublishers.ofString(jsonBody))
					.build();

			HttpResponse<String> response = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());

			log.info("Gemini response status: {}", response.statusCode());
			log.info("Gemini full response body:\n{}", response.body());

			String aiResponse = parseGeminiResponse(response.body());
			
			// Add AI response to history
			GeminiContent aiContent = new GeminiContent("model", 
				List.of(new GeminiPart(aiResponse)));
			history.add(aiContent);
			log.info("Added AI response to history. Total messages: {}", history.size());

			log.info("========== CHAT REQUEST END ==========");

			return aiResponse;

		} catch (Exception e) {
			log.error("Error in chat: ", e);
			return "Lỗi: " + e.getClass().getName() + " - " + e.getMessage();
		}
	}

	/**
	 * Overloaded method for backward compatibility (uses default session)
	 */
	public String chat(String userMessage) {
		return chat(userMessage, "default-session");
	}

	/**
	 * Clear chat history for a session
	 */
	public void clearHistory(String sessionId) {
		chatHistory.remove(sessionId);
		log.info("Cleared chat history for session: {}", sessionId);
	}

	/**
	 * Truncate chat history if it exceeds limits
	 */
	private void truncateHistory(String sessionId, List<GeminiContent> history) {
		// Remove oldest messages if exceeding max history size
		while (history.size() > MAX_HISTORY_SIZE) {
			history.remove(0);
			log.info("Truncated history for session {} (size > {})", sessionId, MAX_HISTORY_SIZE);
		}

		// Estimate tokens and remove if necessary
		int estimatedTokens = history.stream()
			.mapToInt(c -> c.parts.stream()
				.mapToInt(p -> p.text.length() / 4) // Rough estimation: 1 token ≈ 4 characters
				.sum())
			.sum();

		if (estimatedTokens > MAX_TOKENS_PER_SESSION) {
			log.warn("History token estimate {} exceeds limit {}", estimatedTokens, MAX_TOKENS_PER_SESSION);
			// Keep system message but remove oldest user/assistant messages
			if (history.size() > 2) {
				history.remove(1);
				log.info("Removed oldest message to reduce token usage");
			}
		}
	}

	/**
	 * Parse Gemini API response using strongly-typed objects
	 */
	private String parseGeminiResponse(String jsonResponse) {
		try {
			log.info("===== PARSING RESPONSE START =====");
			log.info("Response length: {}", jsonResponse.length());
			log.info("Response (first 1000 chars): {}", jsonResponse.substring(0, Math.min(1000, jsonResponse.length())));

			GeminiResponse response = objectMapper.readValue(jsonResponse, GeminiResponse.class);
			log.info("Response parsed successfully");

			// Check for API errors
			if (response.error != null) {
				String errorText = "Lỗi API Gemini";
				if (response.error.code != null) {
					errorText += " (" + response.error.code + ")";
				}
				if (response.error.message != null) {
					errorText += ": " + response.error.message;
				}
				log.error("API returned error: {}", errorText);
				return errorText;
			}

			// Navigate: candidates[0].content.parts[0].text
			if (response.candidates == null || response.candidates.isEmpty()) {
				log.warn("No candidates in response");
				return "Xin lỗi, tôi không thể trả lời lúc này.";
			}

			GeminiCandidate candidate = response.candidates.get(0);
			if (candidate.content == null || candidate.content.parts == null || candidate.content.parts.isEmpty()) {
				log.warn("No content or parts in candidate");
				return "Xin lỗi, tôi không thể trả lời lúc này.";
			}

			String result = candidate.content.parts.get(0).text;
			log.info("Successfully parsed text: {}", result);
			
			// Check if order is ready to be created
			if (result.contains("[ORDER_READY]")) {
				log.info("Order pattern detected, processing order...");
				processOrderFromResponse(result);
				// Remove order-related markers from response text
				result = result.replaceAll("\\[ORDER_READY\\].*?\\[END_ORDER\\]", "").trim();
				log.info("Cleaned response: {}", result);
			}
			
			log.info("===== PARSING RESPONSE END =====");

			return result;

		} catch (Exception e) {
			log.error("Error parsing Gemini response: {}", e.getClass().getName());
			log.error("Error message: {}", e.getMessage());
			log.error("Exception stack trace: ", e);
			return "Lỗi khi phân tích response: " + e.getClass().getName() + " - " + e.getMessage();
		}
	}

	/**
	 * Extract order information from AI response and create order
	 */
	private void processOrderFromResponse(String responseText) {
		try {
			log.info("Processing order from response...");
			
			// Extract customer info using regex patterns
			String customerName = extractField(responseText, "Tên khách[^:]*:\\s*([^\\n]+)");
			String phone = extractField(responseText, "Số điện thoại[^:]*:\\s*([^\\n]+)");
			String address = extractField(responseText, "Địa chỉ[^:]*:\\s*([^\\n]+)");
			String productName = extractField(responseText, "Sản phẩm chọn[^:]*:\\s*([^-\\n]+)");
			
			log.info("Extracted - Name: {}, Phone: {}, Address: {}, Product: {}", 
				customerName, phone, address, productName);
			
			if (customerName == null || phone == null || address == null || productName == null) {
				log.warn("Missing required order information");
				return;
			}
			
			// Find product by name
			Product product = findProductByName(productName.trim());
			if (product == null) {
				log.warn("Product not found: {}", productName);
				return;
			}
			
			// Create checkout request
			CheckoutRequest checkoutRequest = CheckoutRequest.builder()
				.customerName(customerName.trim())
				.phone(phone.trim())
				.address(address.trim())
				.items(Arrays.asList(
					CheckoutRequest.Item.builder()
						.productId(product.getId())
						.quantity(1)
						.build()
				))
				.build();
			
			// Call order service
			Order order = orderService.checkout(checkoutRequest);
			log.info("Order created successfully with ID: {}", order.getId());
			
		} catch (Exception e) {
			log.error("Error processing order: {}", e.getMessage());
			log.error("Stack trace: ", e);
		}
	}
	
	/**
	 * Extract field from response using regex pattern
	 */
	private String extractField(String text, String pattern) {
		java.util.regex.Pattern p = java.util.regex.Pattern.compile(pattern, java.util.regex.Pattern.CASE_INSENSITIVE);
		java.util.regex.Matcher m = p.matcher(text);
		if (m.find()) {
			return m.group(1);
		}
		return null;
	}
	
	/**
	 * Find product by name (case-insensitive search)
	 */
	private Product findProductByName(String productName) {
		try {
			List<Product> allProducts = productService.getAll();
			return allProducts.stream()
				.filter(p -> p.getName().equalsIgnoreCase(productName))
				.findFirst()
				.orElse(null);
		} catch (Exception e) {
			log.error("Error finding product by name: {}", e.getMessage());
			return null;
		}
	}

	private String buildProductContext() {
		StringBuilder context = new StringBuilder();
		context.append("===== THÔNG TIN DANH MỤC VÀ SẢN PHẨM HIỆN CÓ =====\n");
		
		try {
			log.info("Building product context...");
			var categories = categoryService.getAll();
			log.info("Categories count: {}", categories.size());
			
			for (var cat : categories) {
				log.info("Processing category: {}", cat.getName());
				context.append(String.format("\n📦 Danh mục: %s\n", cat.getName()));
				
				var products = productService.getByCategory(cat.getId());
				log.info("Products in category {}: {}", cat.getName(), products.size());
				
				if (products.isEmpty()) {
					context.append("  (Chưa có sản phẩm)\n");
				} else {
					products.stream().limit(5).forEach(p -> 
						context.append(String.format("  • %s: %,d đ - %s\n", 
							p.getName(), 
							p.getPrice().longValue(),
							p.getDescription() != null ? p.getDescription() : ""))
					);
					if (products.size() > 5) {
						context.append(String.format("  ... và %d sản phẩm khác\n", products.size() - 5));
					}
				}
			}
			log.info("Product context built successfully, length: {}", context.length());
		} catch (Exception e) {
			log.error("Error building product context: {}", e.getClass().getName());
			log.error("Error message: {}", e.getMessage());
			log.error("Stack trace: ", e);
			context.append("(Không thể tải thông tin sản phẩm: ").append(e.getMessage()).append(")\n");
		}

		return context.toString();
	}

	// ==================== POJO/Record Classes for Gemini API ====================

	/**
	 * Represents a message part containing text
	 */
	public static class GeminiPart {
		public String text;

		public GeminiPart() {}

		public GeminiPart(String text) {
			this.text = text;
		}
	}

	/**
	 * Represents a message content with role and parts
	 */
	public static class GeminiContent {
		public String role; // "user" or "model"
		public List<GeminiPart> parts;

		public GeminiContent() {}

		public GeminiContent(String role, List<GeminiPart> parts) {
			this.role = role;
			this.parts = parts;
		}
	}

	/**
	 * Represents the complete request to Gemini API
	 */
	public static class GeminiRequest {
		public List<GeminiContent> contents;

		public GeminiRequest() {}

		public GeminiRequest(List<GeminiContent> contents) {
			this.contents = contents;
		}
	}

	/**
	 * Represents an error response from Gemini API
	 */
	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class GeminiError {
		public Integer code;  // Changed from int to Integer to allow null comparison
		public String message;
		public String status;
	}

	/**
	 * Represents a single part in the response
	 */
	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class GeminiResponsePart {
		public String text;
	}

	/**
	 * Represents the content wrapper in response
	 */
	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class GeminiResponseContent {
		public String role;  // "user" or "model"
		public List<GeminiResponsePart> parts;
	}

	/**
	 * Represents a candidate response
	 */
	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class GeminiCandidate {
		public GeminiResponseContent content;
	}

	/**
	 * Represents the complete response from Gemini API
	 */
	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class GeminiResponse {
		public List<GeminiCandidate> candidates;
		public GeminiError error;
	}
}

