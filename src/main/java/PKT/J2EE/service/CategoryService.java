package PKT.J2EE.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import PKT.J2EE.dto.category.CategoryRequest;
import PKT.J2EE.dto.category.CategoryResponse;
import PKT.J2EE.model.Category;
import PKT.J2EE.repository.CategoryRepository;

@Service
@RequiredArgsConstructor
public class CategoryService {
	private final CategoryRepository categoryRepository;

	public List<CategoryResponse> getAll() {
		return categoryRepository.findAll().stream()
				.map(this::toResponse)
				.toList();
	}

	public CategoryResponse create(CategoryRequest request) {
		Category category = Category.builder()
				.name(request.getName())
				.build();
		Category saved = categoryRepository.save(category);
		return toResponse(saved);
	}

	private CategoryResponse toResponse(Category category) {
		return CategoryResponse.builder()
				.id(category.getId())
				.name(category.getName())
				.build();
	}
}
