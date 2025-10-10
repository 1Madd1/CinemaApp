package org.example.cinemaapp.config;

import org.example.cinemaapp.adapters.persistance.repository.UserRepositoryImpl;
import org.example.cinemaapp.adapters.persistance.repository.jpa.UserJpaRepository;
import org.example.cinemaapp.core.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RepositoryConfig {

    @Bean
    UserRepository userRepository(UserJpaRepository userJpaRepository) {
        return UserRepositoryImpl.builder()
                .userJpaRepository(userJpaRepository)
                .build();
    }
}
