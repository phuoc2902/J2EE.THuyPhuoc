package PKT.J2EE.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
@RequiredArgsConstructor
@Slf4j
public class GeminiService {
	@Value("${gemini.api.key}")
	private String geminiApiKey;

	private final ProductService productService;
	private final CategoryService categoryService;
	
	private static final String SYSTEM_PROMPT = """
			Bạn là một tư vấn viên bán hàng chuyên nghiệp cho cửa hàng điện tử PKT Store.
			
			HƯỚNG DẪN:
			1. CHỈ trả lời các câu hỏi liên quan đến: mua sắm, sản phẩm, danh mục, giá cả, thông số kỹ thuật, khuyến nghị sản phẩm
			2. KHÔNG trả lời các câu hỏi nằm ngoài lĩnh vực kinh doanh (chính trị, tôn giáo, y tế, v.v.)
			3. Khi người dùng hỏi câu hỏi không liên quan, hãy từ chối lịch sự và đề xuất chuyển sang topic sản phẩm
			4. Luôn thân thiện, chuyên nghiệp và hữu ích
			5. Khi người dùng yêu cầu khuyến nghị, hãy dựa vào nhu cầu của họ để gợi ý sản phẩm phù hợp
			6. Cung cấp giá sản phẩm nếu người dùng hỏi
			7. Nếu không biết thông tin về sản phẩm nào, hãy xin lỗi và đề xuất liên hệ với bộ phận hỗ trợ
			
			Bạn đang hỗ trợ khách hàng của cửa hàng PKT Store. Hãy luôn thể hiện thái độ tích cực và sẵn sàng giúp đỡ.
			""";

	public String chat(String userMessage) {
		try {
			if (geminiApiKey == null || geminiApiKey.isEmpty()) {
				log.error("API key not configured");
				return "Lỗi: Chưa cấu hình API key Gemini. Vui lòng thêm gemini.api.key vào application.yml";
			}

			log.info("========== CHAT REQUEST START ==========");
			log.info("User message: {}", userMessage);

			String productContext = buildProductContext();
			log.info("Product context length: {}", productContext.length());
			
			String fullPrompt = SYSTEM_PROMPT + "\n\n" + productContext + "\n\nCâu hỏi khách hàng: " + userMessage;
			log.info("Full prompt length: {}", fullPrompt.length());

			String url = "https://generativelanguage.googleapis.com/v1/models/gemini-2.5-flash:generateContent?key=" + geminiApiKey;

			try {
				// Tạo JSON body một cách an toàn bằng ObjectMapper
				ObjectMapper objectMapper = new ObjectMapper();
				
				// Tạo nested objects
				var textPart = objectMapper.createObjectNode();
				textPart.put("text", fullPrompt);
				
				var partArray = objectMapper.createArrayNode();
				partArray.add(textPart);
				
				var contentObject = objectMapper.createObjectNode();
				contentObject.put("parts", partArray);
				
				var contentArray = objectMapper.createArrayNode();
				contentArray.add(contentObject);
				
				var root = objectMapper.createObjectNode();
				root.put("contents", contentArray);
				
				String jsonBody = objectMapper.writeValueAsString(root);
				log.info("JSON body length: {}", jsonBody.length());
				log.debug("JSON body (first 500 chars): {}", jsonBody.substring(0, Math.min(500, jsonBody.length())));
				
				log.info("Sending request to Gemini API URL: {}", url);
				
				HttpClient client = HttpClient.newHttpClient();
				HttpRequest request = HttpRequest.newBuilder()
						.uri(new URI(url))
						.header("Content-Type", "application/json")
						.POST(HttpRequest.BodyPublishers.ofString(jsonBody))
						.build();

				HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
				
				log.info("Gemini response status: {}", response.statusCode());
				log.info("Gemini response headers: {}", response.headers());
				log.info("Gemini full response body:\n{}", response.body());

				String result = parseGeminiResponse(response.body());
				log.info("Parsed result: {}", result);
				log.info("========== CHAT REQUEST END ==========");
				
				return result;
				
			} catch (Exception e) {
				log.error("Error creating JSON body: {}", e.getClass().getName());
				log.error("Error message: {}", e.getMessage());
				log.error("Stack trace: ", e);
				throw e;
			}

		} catch (Exception e) {
			log.error("Error in chat: ", e);
			log.error("Exception stack trace: ", e);
			return "Lỗi: " + e.getClass().getName() + " - " + e.getMessage();
		}
	}

	// Phương thức này đã bỏ - ObjectMapper sẽ xử lý JSON escaping
	// private String escapeJson(String text) { ...}

	private String parseGeminiResponse(String jsonResponse) {
		try {
			log.info("===== PARSING RESPONSE START =====");
			log.info("Response length: {}", jsonResponse.length());
			log.info("Response (first 1000 chars): {}", jsonResponse.substring(0, Math.min(1000, jsonResponse.length())));
			
			ObjectMapper mapper = new ObjectMapper();
			JsonNode root = mapper.readTree(jsonResponse);
			log.info("Root JSON parsed successfully");
			log.info("Root node field names: {}", root.fieldNames().hasNext() ? String.join(", ", (Iterable<String>) () -> root.fieldNames()) : "EMPTY");
			
			// Check for API error first
			JsonNode errorNode = root.get("error");
			if (errorNode != null) {
				JsonNode errorMessage = errorNode.get("message");
				JsonNode errorCode = errorNode.get("code");
				String errorText = "Lỗi API Gemini";
				if (errorCode != null) {
					errorText += " (" + errorCode.asText() + ")";
				}
				if (errorMessage != null) {
					errorText += ": " + errorMessage.asText();
				}
				log.error("API returned error: {}", errorText);
				return errorText;
			}
			
			// Navigate to: candidates[0].content.parts[0].text
			JsonNode candidates = root.get("candidates");
			log.info("Candidates node: {}", candidates);
			log.info("Candidates is null: {}", candidates == null);
			log.info("Candidates is empty: {}", candidates != null && candidates.isEmpty());
			
			if (candidates == null || candidates.isEmpty()) {
				log.warn("No candidates in response");
				log.warn("Available top-level keys: {}", String.join(", ", (Iterable<String>) () -> root.fieldNames()));
				return "Xin lỗi, tôi không thể trả lời lúc này.";
			}
			
			JsonNode firstCandidate = candidates.get(0);
			log.info("First candidate: {}", firstCandidate);
			
			JsonNode content = firstCandidate.get("content");
			log.info("Content node: {}", content);
			
			if (content == null) {
				log.warn("No content in candidate");
				log.warn("Candidate keys: {}", String.join(", ", (Iterable<String>) () -> firstCandidate.fieldNames()));
				return "Xin lỗi, tôi không thể trả lời lúc này.";
			}
			
			JsonNode parts = content.get("parts");
			log.info("Parts node: {}", parts);
			log.info("Parts is null: {}", parts == null);
			log.info("Parts is empty: {}", parts != null && parts.isEmpty());
			
			if (parts == null || parts.isEmpty()) {
				log.warn("No parts in content");
				log.warn("Content keys: {}", String.join(", ", (Iterable<String>) () -> content.fieldNames()));
				return "Xin lỗi, tôi không thể trả lời lúc này.";
			}
			
			JsonNode firstPart = parts.get(0);
			log.info("First part: {}", firstPart);
			
			JsonNode textNode = firstPart.get("text");
			log.info("Text node: {}", textNode);
			
			if (textNode == null) {
				log.warn("No text in part");
				log.warn("Part keys: {}", String.join(", ", (Iterable<String>) () -> firstPart.fieldNames()));
				return "Xin lỗi, tôi không thể trả lời lúc này.";
			}
			
			String result = textNode.asText();
			log.info("Successfully parsed text: {}", result);
			log.info("===== PARSING RESPONSE END =====");
			return result;
			
		} catch (Exception e) {
			log.error("Error parsing Gemini response: {}", e.getClass().getName());
			log.error("Error message: {}", e.getMessage());
			log.error("Exception stack trace: ", e);
			return "Lỗi khi phân tích response: " + e.getClass().getName() + " - " + e.getMessage();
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
}

