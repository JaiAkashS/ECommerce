package com.csgrad.ecommerce;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.csgrad.ecommerce.domain.Product;
import com.csgrad.ecommerce.repository.ProductRepository;

@SpringBootApplication
public class EcommerceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcommerceApplication.class, args);
	}

	// @Bean
	// CommandLineRunner seedData(ProductRepository productRepository) {
	// return args -> {
	// Product p = new Product(null, "Mouse", "Bluetooth Mouse", 50, new
	// BigDecimal("599.9"));
	// productRepository.save(p);

	// System.out.println("All products" + productRepository.findAll());
	// };
	// }
}
