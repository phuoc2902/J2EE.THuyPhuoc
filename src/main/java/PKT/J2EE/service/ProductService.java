package PKT.J2EE.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import PKT.J2EE.dto.product.ProductRequest;
import PKT.J2EE.exception.ResourceNotFoundException;
import PKT.J2EE.model.Product;
import PKT.J2EE.repository.ProductRepository;

@Service
@RequiredArgsConstructor
public class ProductService {
	private final ProductRepository productRepository;

	public List<Product> getAll() {
		return productRepository.findAll();
	}

	public Product getById(String id) {
		return productRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
	}

	public List<Product> getByCategory(String categoryId) {
		return productRepository.findByCategory(categoryId);
	}

	public Product create(ProductRequest request) {
		Product product = Product.builder()
				.name(request.getName())
				.description(request.getDescription())
				.price(request.getPrice())
				.imageUrl(request.getImageUrl())
				.category(request.getCategory())
				.build();
		return productRepository.save(product);
	}

	public Product update(String id, ProductRequest request) {
		Product existing = getById(id);

		existing.setName(request.getName());
		existing.setDescription(request.getDescription());
		existing.setPrice(request.getPrice());
		existing.setImageUrl(request.getImageUrl());
		existing.setCategory(request.getCategory());

		return productRepository.save(existing);
	}

	public void delete(String id) {
		Product existing = getById(id);
		productRepository.delete(existing);
	}
}

