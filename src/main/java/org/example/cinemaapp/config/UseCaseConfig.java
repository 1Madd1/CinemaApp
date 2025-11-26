package org.example.cinemaapp.config;

import org.example.cinemaapp.core.repository.*;
import org.example.cinemaapp.core.usecase.*;
import org.example.cinemaapp.core.usecase.impl.*;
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

    @Bean
    MovieUseCase movieUseCase(MovieRepository movieRepository) {
        return MovieUseCaseImpl.builder()
                .movieRepository(movieRepository)
                .build();
    }

    @Bean
    CinemaUseCase cinemaUseCase(CinemaRepository cinemaRepository,
                                AuditoriumRepository auditoriumRepository,
                                SeatRepository seatRepository) {
        return CinemaUseCaseImpl.builder()
                .cinemaRepository(cinemaRepository)
                .auditoriumRepository(auditoriumRepository)
                .seatRepository(seatRepository)
                .build();
    }

    @Bean
    SeatUseCase seatUseCase(SeatRepository seatRepository) {
        return SeatUseCaseImpl.builder()
                .seatRepository(seatRepository)
                .build();
    }

    @Bean
    AuditoriumUseCase auditoriumUseCase(AuditoriumRepository auditoriumRepository) {
        return AuditoriumUseCaseImpl.builder()
                .auditoriumRepository(auditoriumRepository)
                .build();
    }

    @Bean
    ShowtimeUseCase showtimeUseCase(ShowtimeRepository showtimeRepository) {
        return ShowtimeUseCaseImpl.builder()
                .showtimeRepository(showtimeRepository)
                .build();
    }
}
