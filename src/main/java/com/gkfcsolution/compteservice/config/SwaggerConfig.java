package com.gkfcsolution.compteservice.config;

import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Created on 2025 at 17:39
 * File: null.java
 * Project: compte-service
 *
 * @author Frank GUEKENG
 * @date 15/10/2025
 * @time 17:39
 */
@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("GKFC Solutions API")
                        .version("1.0.0")
                        .description("Documentation de l’API REST de GKFC Solutions")
                        .contact(new Contact()
                                .name("Frank GUEKENG")
                                .email("contact@gkfcsolutions.com")));
    }
}
