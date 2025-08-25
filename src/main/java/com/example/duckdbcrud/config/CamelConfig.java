package com.example.duckdbcrud.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Configuration
public class CamelConfig {

    Logger logger = LoggerFactory.getLogger(CamelConfig.class);
    @Value("${camel.servlet.name:CamelServlet}")
    private String servletName;

}
