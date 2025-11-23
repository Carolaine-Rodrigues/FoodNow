package foodNow.delivery.infrastructure.repository;

import foodNow.delivery.infrastructure.entity.Order;
import foodNow.delivery.infrastructure.entity.ProductOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductOrderRepository extends JpaRepository<ProductOrder,Order> {
}
