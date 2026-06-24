package ma.enset.tp03.product.repositories;

import ma.enset.tp03.product.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByNameContainingIgnoreCase(String keyword);

    List<Product> findByPriceBetween(double minPrice, double maxPrice);

    @Query("select p from Product p where p.quantity < :threshold order by p.quantity asc")
    List<Product> findLowStock(@Param("threshold") int threshold);

    @Query("""
            select p from Product p
            where lower(p.name) like lower(concat('%', :keyword, '%'))
               or cast(p.price as string) like concat('%', :keyword, '%')
            order by p.name asc
            """)
    List<Product> search(@Param("keyword") String keyword);
}
