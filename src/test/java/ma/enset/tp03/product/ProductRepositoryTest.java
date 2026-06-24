package ma.enset.tp03.product;

import ma.enset.tp03.product.entities.Product;
import ma.enset.tp03.product.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void shouldAddProducts() {
        Product saved = productRepository.save(new Product(null, "Clavier", 299.0, 50));
        assertThat(saved.getId()).isNotNull();
    }

    @Test
    void shouldFindAllProducts() {
        productRepository.save(new Product(null, "Ecran", 2499.0, 15));
        productRepository.save(new Product(null, "Webcam", 399.0, 30));

        List<Product> products = productRepository.findAll();
        assertThat(products).hasSizeGreaterThanOrEqualTo(2);
    }

    @Test
    void shouldFindOneProduct() {
        Product saved = productRepository.save(new Product(null, "Casque", 599.0, 20));
        Product found = productRepository.findById(saved.getId()).orElseThrow();

        assertThat(found.getName()).isEqualTo("Casque");
    }

    @Test
    void shouldSearchProducts() {
        productRepository.save(new Product(null, "Tablette graphique", 1200.0, 5));
        productRepository.save(new Product(null, "Stylo", 15.0, 200));

        List<Product> byName = productRepository.findByNameContainingIgnoreCase("tablette");
        List<Product> byPrice = productRepository.findByPriceBetween(10, 100);
        List<Product> byKeyword = productRepository.search("stylo");

        assertThat(byName).hasSize(1);
        assertThat(byPrice).hasSize(1);
        assertThat(byKeyword).hasSize(1);
    }

    @Test
    void shouldUpdateProduct() {
        Product saved = productRepository.save(new Product(null, "Imprimante", 1599.0, 8));
        saved.setPrice(1499.0);
        saved.setQuantity(6);

        Product updated = productRepository.save(saved);
        assertThat(updated.getPrice()).isEqualTo(1499.0);
        assertThat(updated.getQuantity()).isEqualTo(6);
    }

    @Test
    void shouldDeleteProduct() {
        Product saved = productRepository.save(new Product(null, "Scanner", 899.0, 3));
        long countBefore = productRepository.count();

        productRepository.deleteById(saved.getId());

        assertThat(productRepository.count()).isEqualTo(countBefore - 1);
    }

    @Test
    void shouldFindLowStockProducts() {
        productRepository.save(new Product(null, "Cable USB", 49.0, 3));
        productRepository.save(new Product(null, "Hub USB", 199.0, 50));

        List<Product> lowStock = productRepository.findLowStock(10);
        assertThat(lowStock).extracting(Product::getName).contains("Cable USB");
    }
}
