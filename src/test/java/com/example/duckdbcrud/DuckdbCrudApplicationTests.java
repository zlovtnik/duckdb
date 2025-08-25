package com.example.duckdbcrud;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@ActiveProfiles("test")
class DuckdbCrudApplicationTests {

    @Test
    void contextLoads() {
        // Test that the application context loads successfully
    }
}
