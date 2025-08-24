package com.javaguides.spring_boot_testing.integration;

import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;

public abstract class AbstractContainerBaseTest {

    static final MySQLContainer MY_SQL_CONTAINER;

    static {
        MY_SQL_CONTAINER = new MySQLContainer("mysql:8.0.36")
                .withDatabaseName("test")
                .withUsername("test")
                .withPassword("test");
        
        MY_SQL_CONTAINER.start();
    }

    @DynamicPropertySource // A Spring annotation used to register dynamic properties for the Spring ApplicationContext at test runtime.
    public static void dynamicPropertySource(DynamicPropertyRegistry registry){
        //Spring Boot needs these values to auto-configure a connection to the database. Instead of using hardcoded or .properties-file values,
        // you're telling Spring: “Use the values from the Docker container that Testcontainers just started.”
        registry.add("spring.datasource.url",MY_SQL_CONTAINER::getJdbcUrl);
        registry.add("spring.datasource.username",MY_SQL_CONTAINER::getUsername);
        registry.add("spring.datasource.password",MY_SQL_CONTAINER::getPassword);
    }
}
