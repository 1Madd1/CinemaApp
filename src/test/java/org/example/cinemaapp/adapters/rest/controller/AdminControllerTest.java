package org.example.cinemaapp.adapters.rest.controller;

import org.example.cinemaapp.adapters.rest.dto.AuditoriumDto;
import org.example.cinemaapp.adapters.rest.dto.CinemaDto;
import org.example.cinemaapp.adapters.rest.dto.MovieDto;
import org.example.cinemaapp.adapters.rest.dto.SeatDto;
import org.example.cinemaapp.core.domain.entity.Movie;
import org.example.cinemaapp.core.domain.entity.enums.SeatType;
import org.example.cinemaapp.core.repository.page.PageObject;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.Collection;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@TestPropertySource(properties = {
        "spring.security.user.name=admin",
        "spring.security.user.password=password"
})
@Testcontainers
@Transactional
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class AdminControllerTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer("postgres:15.1");

    @Autowired
    TestRestTemplate restTemplate;

    private String username = "admin";
    private String password = "password";

    @Test
    void connectionEstablished() {
        assertThat(postgres.isCreated()).isTrue();
        assertThat(postgres.isRunning()).isTrue();
    }

    @Test
    void shouldFindAllMovies() {

        ResponseEntity<PageObject<MovieDto>> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                "/admin/movie",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<PageObject<MovieDto>>() {}
        );

        PageObject<MovieDto> movieDtos = response.getBody();

        assertThat(movieDtos).isNotNull();
        assertThat(movieDtos.getData().size()).isEqualTo(3);


    }

    @Test
    void shouldFindMovieWhenValidMovieId() {

        ResponseEntity<MovieDto> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/movie/0dd77a39-edfa-4363-b392-0fcb41ce4e8b",
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        MovieDto movieDto = response.getBody();

        assertThat(movieDto).isNotNull();
        assertThat(movieDto.getId().toString()).isEqualTo("0dd77a39-edfa-4363-b392-0fcb41ce4e8b");

    }

    //Add rest of unit tests and see how to make integration tests


}