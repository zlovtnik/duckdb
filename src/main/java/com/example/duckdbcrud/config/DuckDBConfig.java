package com.example.duckdbcrud.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;


import javax.sql.DataSource;

@Configuration
public class DuckDBConfig {
    private static final Logger logger = LoggerFactory.getLogger(DuckDBConfig.class);

    @Bean
    @Primary
    @ConfigurationProperties("spring.datasource")
    public DataSourceProperties dataSourceProperties() {
        logger.debug("Loading DataSourceProperties");
        return new DataSourceProperties();
    }
    
    @Bean
    @Primary
    public DataSource dataSource(DataSourceProperties props) {
        logger.debug("Initializing DataSource bean");
        return props
                .initializeDataSourceBuilder()
                .build();
    }
}
