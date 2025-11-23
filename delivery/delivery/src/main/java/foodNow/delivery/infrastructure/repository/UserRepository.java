package foodNow.delivery.infrastructure.repository;

import foodNow.delivery.infrastructure.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
}
