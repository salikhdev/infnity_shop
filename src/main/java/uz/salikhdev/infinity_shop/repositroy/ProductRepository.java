package uz.salikhdev.infinity_shop.repositroy;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uz.salikhdev.infinity_shop.entity.product.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Long id(Long id);
}
