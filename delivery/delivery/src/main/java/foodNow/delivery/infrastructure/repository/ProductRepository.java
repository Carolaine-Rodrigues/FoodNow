package foodNow.delivery.infrastructure.repository;

import foodNow.delivery.infrastructure.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
