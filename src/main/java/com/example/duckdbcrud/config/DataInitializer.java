package com.example.duckdbcrud.config;

import com.example.duckdbcrud.model.Product;
import com.example.duckdbcrud.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {
    
    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);
    
    private final ProductRepository productRepository;
    
    @Autowired
    public DataInitializer(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() == 0) {
            initializeData();
        }
    }
    
    private void initializeData() {
        final int targetInsertSize = 5;
        logger.info("Seeding {} sample products...", targetInsertSize);
        Product product1 = new Product(1L, "Laptop", "High-performance laptop for development", 
                                      new BigDecimal("1299.99"), 10);
        Product product2 = new Product(2L, "Smartphone", "Latest Android smartphone", 
                                      new BigDecimal("699.99"), 25);
        Product product3 = new Product(3L, "Headphones", "Wireless noise-cancelling headphones", 
                                      new BigDecimal("199.99"), 50);
        Product product4 = new Product(4L, "Keyboard", "Mechanical gaming keyboard", 
                                      new BigDecimal("89.99"), 30);
        Product product5 = new Product(5L, "Mouse", "Wireless optical mouse", 
                                      new BigDecimal("29.99"), 75);

        productRepository.save(product1);
        productRepository.save(product2);
        productRepository.save(product3);
        productRepository.save(product4);
        productRepository.save(product5);

        long finalCount = productRepository.count();
        logger.info("Sample data seed complete: intended {} products, actual count {}", targetInsertSize, finalCount);
    }
}
