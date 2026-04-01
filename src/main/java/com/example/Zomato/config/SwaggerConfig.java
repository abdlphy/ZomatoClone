package com.example.Zomato.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
@Configuration
public class SwaggerConfig {
@Bean
    public OpenAPI customOpenAPI(){
    return new OpenAPI()
            .info(new Info()
                    .title("Zomato API")
                    .description("Zomato API description")
                    .version("v1.0")
                    .contact(new Contact()
                            .name("Abdul Rahim")
                            .email("backend@company.com"))
                    .license(new License()
                            .name("Apache 3.0")));

}
}
