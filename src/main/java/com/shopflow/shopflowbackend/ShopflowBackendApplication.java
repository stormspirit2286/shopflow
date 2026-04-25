package com.shopflow.shopflowbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class ShopflowBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShopflowBackendApplication.class, args);
    }

}
