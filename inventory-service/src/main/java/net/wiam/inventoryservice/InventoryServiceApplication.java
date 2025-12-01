package net.wiam.inventoryservice;

import net.wiam.inventoryservice.entities.Product;
import net.wiam.inventoryservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner start(ProductRepository productRepository ) {
        return args -> {
            productRepository.save(Product.builder()
                    .name("Computer")
                    .price(34000)
                    .quantity(12)
                    .build());
            productRepository.save(Product.builder()
                    .name("Phone")
                    .price(54000)
                    .quantity(10)
                    .build());
            productRepository.save(Product.builder()
                    .name("Printer")
                    .price(64000)
                    .quantity(15)
                    .build());

        };
    }
}
