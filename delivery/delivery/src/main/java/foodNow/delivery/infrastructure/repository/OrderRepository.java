package foodNow.delivery.infrastructure.repository;

import foodNow.delivery.infrastructure.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {
}
