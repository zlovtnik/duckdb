package com.example.duckdbcrud.config;

import org.apache.camel.component.servlet.CamelHttpTransportServlet;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Configuration
public class CamelConfig {

    Logger logger = LoggerFactory.getLogger(CamelConfig.class);
    
    @Bean
    public ServletRegistrationBean<CamelHttpTransportServlet> servletRegistrationBean() {
        logger.info("Registering CamelTransportServlet");
        ServletRegistrationBean<CamelHttpTransportServlet> servlet = 
            new ServletRegistrationBean<>(new CamelHttpTransportServlet(), "/api/*");
        servlet.setName("CamelTransportServlet");
        return servlet;
    }
}
