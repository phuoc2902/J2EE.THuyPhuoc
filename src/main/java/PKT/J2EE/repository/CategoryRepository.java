package PKT.J2EE.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import PKT.J2EE.model.Category;

@Repository
public interface CategoryRepository extends MongoRepository<Category, String> {
}
