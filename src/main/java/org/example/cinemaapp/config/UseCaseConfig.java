package org.example.cinemaapp.config;

import org.example.cinemaapp.core.repository.UserRepository;
import org.example.cinemaapp.core.usecase.UserUseCase;
import org.example.cinemaapp.core.usecase.impl.UserUseCaseImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    UserUseCase userUseCase(UserRepository userRepository) {
        return UserUseCaseImpl.builder()
                .userRepository(userRepository)
                .build();
    }
}
