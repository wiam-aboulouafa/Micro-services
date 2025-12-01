package net.wiam.customerservice;

import net.wiam.customerservice.entities.Customer;
import net.wiam.customerservice.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);

    }
    @Bean
    CommandLineRunner start(CustomerRepository customerRepository) {
        return args -> {
            customerRepository.save(Customer.builder()
                    .name("John").email("jo@gmail.com").build());
            customerRepository.save(Customer.builder()
                    .name("wiam").email("wi@gmail.com").build());
            customerRepository.save(Customer.builder()
                    .name("hind").email("hi@gmail.com").build());

        };
    }

}
