package com.ZEST.JAVA.TEST.swagger;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

        @Bean
        public OpenAPI customOpenAPI() {
            return new OpenAPI()
                    .info(new Info()
                            .title("Java Backend Developer Hiring Assignment")
                            .version("1.0")
                            .description("Spring Boot Product CRUD Application")
                            .contact(new Contact()
                                    .name("Zest Team"))
                            .license(new License()
                                    .name("Apache 2.0")
                                    .url("http://springdoc.org")));
        }
    }

