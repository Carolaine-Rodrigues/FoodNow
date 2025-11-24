package foodNow.delivery.infrastructure.repository;

import foodNow.delivery.infrastructure.entity.ProductIngredientOption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductIngredientOptionRepository extends JpaRepository<ProductIngredientOption, Long> {
}
