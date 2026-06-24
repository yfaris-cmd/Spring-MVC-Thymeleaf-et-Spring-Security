package ma.enset.tp03.config;

import lombok.RequiredArgsConstructor;
import ma.enset.tp03.product.entities.Product;
import ma.enset.tp03.product.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        if (productRepository.count() > 0) {
            return;
        }

        productRepository.save(new Product(null, "Clavier mecanique", 899.0, 25));
        productRepository.save(new Product(null, "Ecran 27 pouces", 2499.0, 8));
        productRepository.save(new Product(null, "Webcam HD", 399.0, 5));
        productRepository.save(new Product(null, "Casque Bluetooth", 599.0, 15));
        productRepository.save(new Product(null, "Souris sans fil", 199.0, 40));
    }
}
