package com.example.ust.monolithic_application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.example.ust")
// scanning the root com.example.ust package so that
// controllers/services/repositories declared under
// com.example.ust.products are discovered by Spring.
public class ProductsApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductsApplication.class, args);
	}

}
