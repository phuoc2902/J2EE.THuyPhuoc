package PKT.J2EE.controller;

import java.io.IOException;
import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;
import PKT.J2EE.dto.product.ProductRequest;
import PKT.J2EE.model.Product;
import PKT.J2EE.service.FileUploadService;
import PKT.J2EE.service.ProductService;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ProductController {
	private final ProductService productService;
	private final FileUploadService fileUploadService;

	@GetMapping("/products")
	public ResponseEntity<List<Product>> getAllPublic() {
		return ResponseEntity.ok(productService.getAll());
	}

	@GetMapping("/products/{id}")
	public ResponseEntity<Product> getByIdPublic(@PathVariable String id) {
		return ResponseEntity.ok(productService.getById(id));
	}

	@GetMapping("/products/category/{categoryId}")
	public ResponseEntity<List<Product>> getByCategory(@PathVariable String categoryId) {
		return ResponseEntity.ok(productService.getByCategory(categoryId));
	}

	@PostMapping("/admin/upload")
	public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
		String fileUrl = fileUploadService.uploadFile(file);
		return ResponseEntity.ok(fileUrl);
	}

	@PostMapping("/admin/products")
	public ResponseEntity<Product> createAdmin(@Valid @RequestBody ProductRequest request) {
		return ResponseEntity.ok(productService.create(request));
	}

	@PutMapping("/admin/products/{id}")
	public ResponseEntity<Product> updateAdmin(@PathVariable String id, @Valid @RequestBody ProductRequest request) {
		return ResponseEntity.ok(productService.update(id, request));
	}

	@DeleteMapping("/admin/products/{id}")
	public ResponseEntity<Void> deleteAdmin(@PathVariable String id) {
		productService.delete(id);
		return ResponseEntity.noContent().build();
	}
}


