package PKT.J2EE.config;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import PKT.J2EE.model.Category;
import PKT.J2EE.repository.CategoryRepository;

@Component
@RequiredArgsConstructor
public class CategoryDataLoader implements CommandLineRunner {
	private final CategoryRepository categoryRepository;

	@Override
	public void run(String... args) throws Exception {
		if (categoryRepository.count() == 0) {
			List<String> categoryNames = Arrays.asList(
					"Laptop",
					"Desktop",
					"Android",
					"iPhone",
					"RAM",
					"SSD",
					"Mainboard",
					"HeadPhone",
					"EarBud",
					"Speaker",
					"Gaming",
					"Console",
					"Handhelds"
			);

			categoryNames.forEach(name -> {
				Category category = Category.builder()
						.name(name)
						.build();
				categoryRepository.save(category);
			});
		}
	}
}
