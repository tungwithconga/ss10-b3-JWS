package ra.ss10b3.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import ra.ss10b3.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Product findBySku(String sku);

    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity - :quantity WHERE p.sku = :sku")
    int exportProduct(String sku, Long quantity);
}
