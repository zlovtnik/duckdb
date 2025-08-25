package com.example.duckdbcrud;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DuckdbCrudApplication {

    public static void main(String[] args) {
        Logger logger = LoggerFactory.getLogger(DuckdbCrudApplication.class);

        logger.info("Starting DuckDB CRUD Application");
        SpringApplication.run(DuckdbCrudApplication.class, args);
    }
}
