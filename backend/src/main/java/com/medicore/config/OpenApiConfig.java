package com.medicore.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Collections;

/**
 * OpenAPI/Swagger configuration.
 */
@Configuration
public class OpenApiConfig {

    @Value("${spring.application.name:MediCore Hospital Management System}")
    private String appName;

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title(appName)
                        .description("Hospital Management System API - " +
                                "A comprehensive web application for managing hospital operations. " +
                                "Includes patient records, doctor management, staff management, " +
                                "medicine inventory, and facility tracking.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("MediCore Team")
                                .email("support@medicore.example.com"))
                        .license(new io.swagger.v3.oas.models.info.License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(Collections.singletonList(
                        new Server()
                                .url("/api")
                                .description("API Server")
                ));
    }
}