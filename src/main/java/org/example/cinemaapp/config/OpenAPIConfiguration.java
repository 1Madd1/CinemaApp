package org.example.cinemaapp.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenAPIConfiguration {

    @Bean
    public OpenAPI defineOpenApi() {
        Server server = new Server();
        server.setUrl("http://localhost:8080");
        server.setDescription("Development");

        Contact myContact = new Contact();
        myContact.setName("Djordje Krstic");
        myContact.setEmail("krsticdjordje372@gmail.com");

        Info information = new Info()
                .title("Cinema App API")
                .version("1.0")
                .description("A Cinema Ticketing service app that allows users to search for movies in different cinemas, " +
                        "order seats for movies and pay it online using this app.")
                .contact(myContact);
        return new OpenAPI().info(information).servers(List.of(server));
    }
}
