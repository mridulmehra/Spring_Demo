package com.epam.campus.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI employeeApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Campus Employee API")
                        .description("REST API for managing employees, including create, read, update, delete, and paginated listing operations.")
                        .version("v1")
                        .contact(new Contact().name("Campus API Team"))
                        .license(new License().name("Internal Use")));
    }
}

