package com.mahotsav.cricket.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {
    
    @Bean
    public OpenAPI cricketManagementAPI() {
        Server localServer = new Server();
        localServer.setUrl("http://localhost:8078");
        localServer.setDescription("Local Development Server");
        
        Contact contact = new Contact();
        contact.setName("Mahotsav Cricket Management");
        contact.setEmail("support@mahotsavcricket.com");
        
        License license = new License()
                .name("MIT License")
                .url("https://opensource.org/licenses/MIT");
        
        Info info = new Info()
                .title("Mahotsav Cricket Management API")
                .version("1.0.0")
                .description("Comprehensive API for managing cricket tournaments, teams, players, matches, and statistics")
                .contact(contact)
                .license(license);
        
        return new OpenAPI()
                .info(info)
                .servers(List.of(localServer));
    }
}
