package PKT.J2EE.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import PKT.J2EE.model.Order;

@Repository
public interface OrderRepository extends MongoRepository<Order, String> {
}

