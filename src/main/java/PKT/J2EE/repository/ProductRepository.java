package PKT.J2EE.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import PKT.J2EE.model.Product;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
	List<Product> findByCategory(String category);
}

