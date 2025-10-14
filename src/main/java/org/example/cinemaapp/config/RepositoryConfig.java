package org.example.cinemaapp.config;

import org.example.cinemaapp.adapters.persistance.repository.*;
import org.example.cinemaapp.adapters.persistance.repository.jpa.*;
import org.example.cinemaapp.core.repository.*;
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

    @Bean
    MovieRepository movieRepository(MovieJpaRepository movieJpaRepository) {
        return MovieRepositoryImpl.builder()
                .movieJpaRepository(movieJpaRepository)
                .build();
    }

    @Bean
    CinemaRepository cinemaRepository(CinemaJpaRepository cinemaJpaRepository) {
        return CinemaRepositoryImpl.builder()
                .cinemaJpaRepository(cinemaJpaRepository)
                .build();
    }

    @Bean
    SeatRepository seatRepository(SeatJpaRepository seatJpaRepository) {
        return SeatRepositoryImpl.builder()
                .seatJpaRepository(seatJpaRepository)
                .build();
    }

    @Bean
    ShowtimeRepository showtimeRepository(ShowtimeJpaRepository showtimeJpaRepository) {
        return ShowtimeRepositoryImpl.builder()
                .showtimeJpaRepository(showtimeJpaRepository)
                .build();
    }

    @Bean
    AuditoriumRepository auditoriumRepository(AuditoriumJpaRepository auditoriumJpaRepository) {
        return AuditoriumRepositoryImpl.builder()
                .auditoriumJpaRepository(auditoriumJpaRepository)
                .build();
    }
}
