package org.example.cinemaapp.config;

import org.example.cinemaapp.adapters.persistance.repository.*;
import org.example.cinemaapp.adapters.persistance.repository.jpa.*;
import org.example.cinemaapp.adapters.persistance.repository.paging.*;
import org.example.cinemaapp.core.repository.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RepositoryConfig {

    @Bean
    UserRepository userRepository(UserJpaRepository userJpaRepository,
                                  UserPagingAndSortingRepository userPagingAndSortingRepository) {
        return UserRepositoryImpl.builder()
                .userJpaRepository(userJpaRepository)
                .userPagingAndSortingRepository(userPagingAndSortingRepository)
                .build();
    }

    @Bean
    MovieRepository movieRepository(MovieJpaRepository movieJpaRepository,
                                    MoviePagingAndSortingRepository moviePagingAndSortingRepository) {
        return MovieRepositoryImpl.builder()
                .movieJpaRepository(movieJpaRepository)
                .moviePagingAndSortingRepository(moviePagingAndSortingRepository)
                .build();
    }

    @Bean
    CinemaRepository cinemaRepository(CinemaJpaRepository cinemaJpaRepository,
                                      CinemaPagingAndSortingRepository cinemaPagingAndSortingRepository) {
        return CinemaRepositoryImpl.builder()
                .cinemaJpaRepository(cinemaJpaRepository)
                .cinemaPagingAndSortingRepository(cinemaPagingAndSortingRepository)
                .build();
    }

    @Bean
    SeatRepository seatRepository(SeatJpaRepository seatJpaRepository,
                                  SeatPagingAndSortingRepository seatPagingAndSortingRepository) {
        return SeatRepositoryImpl.builder()
                .seatJpaRepository(seatJpaRepository)
                .seatPagingAndSortingRepository(seatPagingAndSortingRepository)
                .build();
    }

    @Bean
    ShowtimeRepository showtimeRepository(ShowtimeJpaRepository showtimeJpaRepository,
                                          ShowtimePagingAndSortingRepository showtimePagingAndSortingRepository) {
        return ShowtimeRepositoryImpl.builder()
                .showtimeJpaRepository(showtimeJpaRepository)
                .showtimePagingAndSortingRepository(showtimePagingAndSortingRepository)
                .build();
    }

    @Bean
    AuditoriumRepository auditoriumRepository(AuditoriumJpaRepository auditoriumJpaRepository,
                                              AuditoriumPagingAndSortingRepository auditoriumPagingAndSortingRepository) {
        return AuditoriumRepositoryImpl.builder()
                .auditoriumJpaRepository(auditoriumJpaRepository)
                .auditoriumPagingAndSortingRepository(auditoriumPagingAndSortingRepository)
                .build();
    }
}
