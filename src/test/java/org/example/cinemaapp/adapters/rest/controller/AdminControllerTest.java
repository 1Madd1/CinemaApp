package org.example.cinemaapp.adapters.rest.controller;

import org.example.cinemaapp.adapters.rest.dto.*;
import org.example.cinemaapp.core.domain.entity.enums.Genre;
import org.example.cinemaapp.core.domain.entity.enums.SeatType;
import org.example.cinemaapp.core.repository.page.PageObject;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.test.context.TestPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@TestPropertySource(properties = {
        "spring.security.user.name=admin",
        "spring.security.user.password=password"
})
@Testcontainers
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class AdminControllerTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer("postgres:15.1");

    @Autowired
    TestRestTemplate restTemplate;

    private String username = "admin";
    private String password = "password";
    private static MovieDto tempMovieDto = new MovieDto();
    private static CinemaDto tempCinemaDto = new CinemaDto();
    private static AuditoriumDto tempAuditoriumDto1 = new AuditoriumDto();
    private static AuditoriumDto tempAuditoriumDto2 = new AuditoriumDto();
    private static AuditoriumDto tempAuditoriumDto3 = new AuditoriumDto();
    private static UUID tempAuditoriumId = null;
    private static ShowtimeDto tempShowtimeDto = new ShowtimeDto();
    private static SeatDto tempSeatDto = new SeatDto();
    private static UUID tempSavedShowtimeId = null;

    @BeforeAll
    static void setUp() {
        String movieTitle = "Movie Title 10";
        String movieDescription = "Movie Description 10";
        List<Genre> genreList = new ArrayList<>();
        genreList.add(Genre.ACTION);
        genreList.add(Genre.COMEDY);
        LocalDate movieReleaseDate = LocalDate.now().plusYears(1);
        Integer moveDuration = 120;
        String moviePosterUrl = "http://somelink.com/fg556tdh56";

        tempMovieDto.setTitle(movieTitle);
        tempMovieDto.setDescription(movieDescription);
        tempMovieDto.setGenres(genreList);
        tempMovieDto.setReleaseDate(movieReleaseDate);
        tempMovieDto.setDurationInMin(moveDuration);
        tempMovieDto.setPosterUrl(moviePosterUrl);

        tempCinemaDto.setName("Grand Cinema");
        tempCinemaDto.setAddress("123 Main Street");
        tempCinemaDto.setCity("New York");
        tempCinemaDto.setPhoneNumber("+1-555-1234");
        tempCinemaDto.setEmail("info@grandcinema.com");
        tempCinemaDto.setTotalAuditoriums(2);

        tempAuditoriumDto1.setName("Hall 1");
        tempAuditoriumDto1.setTotalSeats(100);

        // Add seats to auditorium 1
        Set<SeatDto> tempSeats1 = new HashSet<>();
        SeatDto tempSeatDto;
        for (int row = 1; row <= 5; row++) {
            for (int seat = 1; seat <= 10; seat++) {
                tempSeatDto = new SeatDto();
                tempSeatDto.setRowLabel("Row " + row);
                tempSeatDto.setSeatNumber(seat);
                tempSeatDto.setSeatType(row == 1 ? SeatType.VIP : SeatType.REGULAR);
                tempSeats1.add(tempSeatDto);
            }
        }
        tempAuditoriumDto1.setSeats(tempSeats1);


        // Create second auditorium with sea
        tempAuditoriumDto2.setName("Hall 2");
        tempAuditoriumDto2.setTotalSeats(60);

        // Add seats to auditorium 2
        Set<SeatDto> tempSeats2 = new HashSet<>();
        for (int row = 1; row <= 3; row++) {
            for (int seat = 1; seat <= 10; seat++) {
                tempSeatDto = new SeatDto();
                tempSeatDto.setRowLabel("Row " + row);
                tempSeatDto.setSeatNumber(seat);

                // Mix of seat types
                if (seat <= 2) {
                    tempSeatDto.setSeatType(SeatType.COUPLE);
                } else if (seat == 3) {
                    tempSeatDto.setSeatType(SeatType.DISABLED);
                } else {
                    tempSeatDto.setSeatType(SeatType.REGULAR);
                }

                tempSeats2.add(tempSeatDto);
            }
        }

        tempAuditoriumDto2.setSeats(tempSeats2);

        // Add auditoriums to cinema
        Set<AuditoriumDto> tempAuditoriumSet = new HashSet<>();
        tempAuditoriumSet.add(tempAuditoriumDto1);
        tempAuditoriumSet.add(tempAuditoriumDto2);
        tempCinemaDto.setAuditoriums(tempAuditoriumSet);

        tempAuditoriumDto3.setName("Some new Auditorium");
        tempAuditoriumDto3.setTotalSeats(80);

        // Add seats to auditorium 3
        Set<SeatDto> tempSeats3 = new HashSet<>();
        for (int row = 1; row <= 6; row++) {
            for (int seat = 1; seat <= 10; seat++) {
                tempSeatDto = new SeatDto();
                tempSeatDto.setRowLabel("Row " + row);
                tempSeatDto.setSeatNumber(seat);
                tempSeatDto.setSeatType(row == 1 ? SeatType.VIP : SeatType.REGULAR);
                tempSeats3.add(tempSeatDto);
            }
        }
        tempAuditoriumDto3.setSeats(tempSeats3);
        tempAuditoriumDto3.setCinemaId(UUID.fromString("3d53d24d-2572-44ae-9d97-a199d116e1bd"));

        // Temp Showtime setup
//        tempShowtimeDto.setCurrency("RSD");
//        tempShowtimeDto.setStartTime(LocalDateTime.now().plusMonths(1));
//        tempShowtimeDto.setEndTime(LocalDateTime.now().plusMonths(1).plusHours(2));
//        tempShowtimeDto.setPrice(BigDecimal.valueOf(430.00));
//        tempShowtimeDto.setAuditoriumId(UUID.fromString("68e06cc0-0ef7-416d-aeef-e7845d47d8bc"));
//        tempShowtimeDto.setMovieId(UUID.fromString("83674366-f708-417d-ac08-4bf334ae2b15"));
    }

    @Test
    @Order(1)
    void connectionEstablished() {
        assertThat(postgres.isCreated()).isTrue();
        assertThat(postgres.isRunning()).isTrue();
    }

    @Test
    @Order(2)
    void shouldFindAllMovies() {

        ResponseEntity<PageObject<MovieDto>> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                "/admin/movie",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<>() {}
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        PageObject<MovieDto> movieDtos = response.getBody();

        assertThat(movieDtos).isNotNull();
        assertThat(movieDtos.getData().size()).isEqualTo(3);
        for (MovieDto movieDto : movieDtos.getData()) {
            assertThat(movieDto.getId()).isNotNull();
        }

    }

    @Test
    @Order(3)
    void shouldFindMovieWhenValidMovieId() {

        String movieId = "0dd77a39-edfa-4363-b392-0fcb41ce4e8b";

        ResponseEntity<MovieDto> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/movie/" + movieId,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        MovieDto movieDto = response.getBody();

        assertThat(movieDto).isNotNull();
        assertThat(movieDto.getId().toString()).isEqualTo(movieId);

    }

    @Test
    @Order(4)
    void shouldGetNotFoundErrorWhenInvalidMovieId() {

        String movieId = "0dd77a39-edfa-4363-b592-0fcb41ce4e8b";

        ResponseEntity<String> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/movie/" + movieId,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).isEqualTo("Movie with id " + movieId + " not found");

    }

    @Test
    @Order(5)
    void shouldSaveMovieWhenGivenValidMovieData() {


        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<MovieDto> request = new HttpEntity<>(tempMovieDto, headers);

        ResponseEntity<MovieDto> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/movie",
                        HttpMethod.POST,
                        request,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(!response.getBody().getId().toString().isEmpty());

        UUID newMovieId = response.getBody().getId();

        assertThat(newMovieId).isNotNull();
        assertThat(response.getBody().getTitle()).isEqualTo(tempMovieDto.getTitle());
        assertThat(response.getBody().getDescription()).isEqualTo(tempMovieDto.getDescription());
        assertThat(response.getBody().getReleaseDate()).isEqualTo(tempMovieDto.getReleaseDate());
        assertThat(response.getBody().getPosterUrl()).isEqualTo(tempMovieDto.getPosterUrl());
        assertThat(response.getBody().getGenres()).isEqualTo(tempMovieDto.getGenres());
        assertThat(response.getBody().getDurationInMin()).isEqualTo(tempMovieDto.getDurationInMin());
    }

    @Test
    @Order(6)
    void shouldUpdateMovieWhenChangingMovieData() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        String movieId = "0dd77a39-edfa-4363-b392-0fcb41ce4e8b";

        ResponseEntity<MovieDto> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/movie/" + movieId,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        MovieDto movieDto = response.getBody();

        movieDto.setDurationInMin(movieDto.getDurationInMin() + 1);
        movieDto.setTitle("Some Title");

        HttpEntity<MovieDto> putRequest = new HttpEntity<>(movieDto, headers);

        ResponseEntity<MovieDto> response2 = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/movie",
                        HttpMethod.PUT,
                        putRequest,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response2.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response2.getBody()).isNotNull();
        assertThat(response2.getBody().getTitle()).isEqualTo(movieDto.getTitle());
        assertThat(response.getBody().getDurationInMin()).isEqualTo(movieDto.getDurationInMin());

    }

    @Test
    @Order(7)
    void shouldRemoveMovieWhenGivenValidMovieId() {

        ResponseEntity<PageObject<MovieDto>> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/movie",
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {}
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        PageObject<MovieDto> movieDtos = response.getBody();

        assertThat(movieDtos).isNotNull();
        assertThat(movieDtos.getData().size()).isEqualTo(4);

        MovieDto movieDto = null;

        for (MovieDto mdto : movieDtos.getData()) {
            if (mdto.getTitle().equals(tempMovieDto.getTitle())) {
                movieDto = mdto;
                break;
            }
        }

        assertThat(movieDto).isNotNull();
        assertThat(movieDto.getId()).isNotNull();
        assertThat(movieDto.getTitle()).isNotNull();
        assertThat(movieDto.getDescription()).isNotNull();
        assertThat(movieDto.getReleaseDate()).isNotNull();
        assertThat(movieDto.getPosterUrl()).isNotNull();
        assertThat(movieDto.getGenres()).isNotNull();
        assertThat(movieDto.getDurationInMin()).isNotNull();

        ResponseEntity<String> response2 = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/movie?movieId=" + movieDto.getId(),
                        HttpMethod.DELETE,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response2.getStatusCode()).isEqualTo(HttpStatus.OK);

        ResponseEntity<String> response3 = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/movie/" + movieDto.getId(),
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response3.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response3.getBody()).isEqualTo("Movie with id " + movieDto.getId() + " not found");

    }

    @Test
    @Order(8)
    void shouldFindAllCinemas() {

        ResponseEntity<PageObject<CinemaDto>> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/cinema",
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<PageObject<CinemaDto>>() {}
                );

        PageObject<CinemaDto> cinemaDtos = response.getBody();

        assertThat(cinemaDtos).isNotNull();
        assertThat(cinemaDtos.getData().size()).isEqualTo(3);


    }

    @Test
    @Order(9)
    void shouldFindCinemaWhenValidCinemaId() {

        String cinemaId = "3d53d24d-2572-44ae-9d97-a199d116e1bd";

        ResponseEntity<CinemaDto> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/cinema/" + cinemaId,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        CinemaDto cinemaDto = response.getBody();

        assertThat(cinemaDto).isNotNull();
        assertThat(cinemaDto.getId().toString()).isEqualTo(cinemaId);
        assertThat(cinemaDto.getName()).isNotNull();
        assertThat(cinemaDto.getEmail()).isNotNull();
        assertThat(cinemaDto.getPhoneNumber()).isNotNull();
        assertThat(cinemaDto.getAddress()).isNotNull();
        assertThat(cinemaDto.getCity()).isNotNull();
        assertThat(cinemaDto.getAuditoriums().size()).isEqualTo(3);
        for (AuditoriumDto auditorium : cinemaDto.getAuditoriums()) {
            assertThat(auditorium.getId()).isNotNull();
            assertThat(auditorium.getName()).isNotNull();
            for (SeatDto seat : auditorium.getSeats()) {
                assertThat(seat.getId()).isNotNull();
                assertThat(seat.getRowLabel()).isNotNull();
            }
        }


    }

    @Test
    @Order(10)
    void shouldGetNotFoundErrorWhenInvalidCinemaId() {

        String cinemaId = "0dd77a39-edfa-4363-b592-0fcba2ce4e8b";

        ResponseEntity<String> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/cinema/" + cinemaId,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).isEqualTo("Cinema with id " + cinemaId + " not found");

    }

    @Test
    @Order(11)
    void shouldSaveCinemaWhenGivenValidCinemaData() {


        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<CinemaDto> request = new HttpEntity<>(tempCinemaDto, headers);

        ResponseEntity<CinemaDto> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/cinema",
                        HttpMethod.POST,
                        request,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(!response.getBody().getId().toString().isEmpty());

        UUID newCinemaId = response.getBody().getId();

        assertThat(newCinemaId).isNotNull();
        assertThat(response.getBody().getName()).isEqualTo(tempCinemaDto.getName());
        assertThat(response.getBody().getCity()).isEqualTo(tempCinemaDto.getCity());
        assertThat(response.getBody().getAddress()).isEqualTo(tempCinemaDto.getAddress());
        assertThat(response.getBody().getEmail()).isEqualTo(tempCinemaDto.getEmail());
        assertThat(response.getBody().getPhoneNumber()).isEqualTo(tempCinemaDto.getPhoneNumber());
        assertThat(response.getBody().getTotalAuditoriums()).isEqualTo(tempCinemaDto.getTotalAuditoriums());
        assertThat(response.getBody().getAuditoriums().size()).isEqualTo(2);
        boolean checkIfAuditoriumWasSaved = false;
        for (AuditoriumDto auditorium : response.getBody().getAuditoriums()) {
            assertThat(auditorium.getId()).isNotNull();
            assertThat(auditorium.getName()).isNotNull();
            if (auditorium.getName().equals(tempAuditoriumDto1.getName())){
                checkIfAuditoriumWasSaved = true;
            }
            if (checkIfAuditoriumWasSaved){
                for (SeatDto seat : auditorium.getSeats()) {
                    assertThat(seat.getId()).isNotNull();
                    assertThat(seat.getRowLabel()).isNotNull();
                }
            }
        }
    }

    @Test
    @Order(12)
    void shouldUpdateCinemaWhenChangingCinemaData() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        String cinemaId = "3d53d24d-2572-44ae-9d97-a199d116e1bd";

        ResponseEntity<CinemaDto> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/cinema/" + cinemaId,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        CinemaDto cinemaDto = response.getBody();

        cinemaDto.setName("Some Name");
        cinemaDto.setAddress("Some Address");

        HttpEntity<CinemaDto> putRequest = new HttpEntity<>(cinemaDto, headers);

        ResponseEntity<CinemaDto> response2 = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/cinema",
                        HttpMethod.PUT,
                        putRequest,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response2.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response2.getBody()).isNotNull();
        assertThat(response2.getBody().getName()).isEqualTo(cinemaDto.getName());
        assertThat(response.getBody().getAddress()).isEqualTo(cinemaDto.getAddress());

    }

    @Test
    @Order(13)
    void shouldRemoveCinemaWhenGivenValidCinemaId() {

        ResponseEntity<PageObject<CinemaDto>> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/cinema",
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        PageObject<CinemaDto> cinemaDtos = response.getBody();

        assertThat(cinemaDtos).isNotNull();
        assertThat(cinemaDtos.getData().size()).isEqualTo(4);

        CinemaDto cinemaDto = null;

        for (CinemaDto cdto : cinemaDtos.getData()) {
            if (cdto.getName().equals(tempCinemaDto.getName())) {
                cinemaDto = cdto;
                break;
            }
        }

        assertThat(cinemaDto.getId()).isNotNull();
        assertThat(cinemaDto.getName()).isNotNull();
        assertThat(cinemaDto.getCity()).isNotNull();
        assertThat(cinemaDto.getAddress()).isNotNull();
        assertThat(cinemaDto.getEmail()).isNotNull();
        assertThat(cinemaDto.getPhoneNumber()).isNotNull();
        assertThat(cinemaDto.getTotalAuditoriums()).isNotNull();

        ResponseEntity<String> response2 = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/cinema?cinemaId=" + cinemaDto.getId(),
                        HttpMethod.DELETE,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response2.getStatusCode()).isEqualTo(HttpStatus.OK);

        ResponseEntity<String> response3 = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/cinema/" + cinemaDto.getId(),
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response3.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response3.getBody()).isEqualTo("Cinema with id " + cinemaDto.getId() + " not found");

    }

    @Test
    @Order(14)
    void shouldFindAllAuditoriums() {

        ResponseEntity<PageObject<AuditoriumDto>> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/auditorium",
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        PageObject<AuditoriumDto> auditoriumDtos = response.getBody();

        assertThat(auditoriumDtos).isNotNull();
        assertThat(auditoriumDtos.getData().size()).isEqualTo(5);


    }

    @Test
    @Order(15)
    void shouldFindAuditoriumWhenValidAuditoriumId() {

        String auditoriumId = "9cb20a87-dd56-4987-8e0b-7c670a0e558b";

        ResponseEntity<AuditoriumDto> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/auditorium/" + auditoriumId,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        AuditoriumDto auditoriumDto = response.getBody();

        assertThat(auditoriumDto).isNotNull();
        assertThat(auditoriumDto.getId().toString()).isEqualTo(auditoriumId);
        assertThat(auditoriumDto.getName()).isNotNull();
        assertThat(auditoriumDto.getCinemaId()).isNotNull();
        assertThat(auditoriumDto.getTotalSeats()).isNotNull();
        assertThat(auditoriumDto.getSeats().size()).isEqualTo(28);
        for (SeatDto seat : auditoriumDto.getSeats()) {
            assertThat(seat.getId()).isNotNull();
            assertThat(seat.getRowLabel()).isNotNull();
        }

    }

    @Test
    @Order(16)
    void shouldGetNotFoundErrorWhenInvalidAuditoriumId() {

        String auditoriumId = "0da77a39-edfa-4363-b592-0fcba2ce4e8b";

        ResponseEntity<String> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/auditorium/" + auditoriumId,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).isEqualTo("Auditorium with id " + auditoriumId + " not found");

    }

    @Test
    @Order(17)
    void shouldSaveAuditoriumWhenGivenValidAuditoriumData() {


        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<AuditoriumDto> request = new HttpEntity<>(tempAuditoriumDto3, headers);

        ResponseEntity<AuditoriumDto> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/auditorium",
                        HttpMethod.POST,
                        request,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        AuditoriumDto auditoriumDto  = response.getBody();

        assertThat(auditoriumDto.getId()).isNotNull();

        if (auditoriumDto.getId() != null) {
            tempAuditoriumId = auditoriumDto.getId();
        }

        assertThat(auditoriumDto.getName()).isEqualTo(tempAuditoriumDto3.getName());
        assertThat(auditoriumDto.getSeats().size()).isEqualTo(60);
        assertThat(auditoriumDto.getTotalSeats()).isEqualTo(tempAuditoriumDto3.getTotalSeats());
        assertThat(auditoriumDto.getCinemaId()).isEqualTo(tempAuditoriumDto3.getCinemaId());
        for (SeatDto seat : auditoriumDto.getSeats()) {
            assertThat(seat.getId()).isNotNull();
            assertThat(seat.getRowLabel()).isNotNull();
        }
    }

    @Test
    @Order(18)
    void shouldSaveSeatsInAuditoriumWhenGivenValidAuditoriumIdAndSeatListWithSeatData() {


        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        List<SeatDto> tempSeats = new ArrayList<>();
        SeatDto tempSeatDto;
        for (int row = 7; row < 8; row++) {
            for (int seat = 1; seat <= 10; seat++) {
                tempSeatDto = new SeatDto();
                tempSeatDto.setRowLabel("Row " + row);
                tempSeatDto.setSeatNumber(seat);
                tempSeatDto.setSeatType(SeatType.REGULAR);
                tempSeatDto.setAuditoriumId(tempAuditoriumId);
                tempSeats.add(tempSeatDto);
            }
        }

        HttpEntity<List<SeatDto>> request = new HttpEntity<>(tempSeats, headers);

        ResponseEntity<List<SeatDto>> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/auditorium/" + tempAuditoriumId + "/seats",
                        HttpMethod.POST,
                        request,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        List<SeatDto> listOfNewSeats  = response.getBody();

        assertThat(listOfNewSeats.size()).isEqualTo(10);
        for (SeatDto seat : listOfNewSeats) {
            assertThat(seat.getId()).isNotNull();
            assertThat(seat.getRowLabel()).isNotNull();
            assertThat(seat.getSeatType()).isEqualTo(SeatType.REGULAR);
            assertThat(seat.getAuditoriumId()).isEqualTo(tempAuditoriumId);
        }

        ResponseEntity<AuditoriumDto> response2 = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/auditorium/" + tempAuditoriumId,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response2.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response2.getBody()).isNotNull();

        AuditoriumDto auditoriumDto = response2.getBody();

        assertThat(auditoriumDto.getId()).isNotNull();
        int counter = 0;
        for (SeatDto seat : listOfNewSeats) {
            if (auditoriumDto.getSeats().contains(seat)) {
                counter++;
            }
        }
        assertThat(counter).isEqualTo(10);
    }

    @Test
    @Order(19)
    void shouldUpdateSeatsInAuditoriumWhenGivenValidAuditoriumIdAndSeatListWithUpdatedSeatData() {


        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        ResponseEntity<AuditoriumDto> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/auditorium/" + tempAuditoriumId,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        AuditoriumDto auditoriumDto = response.getBody();

        assertThat(auditoriumDto).isNotNull();
        assertThat(auditoriumDto.getId()).isNotNull();
        assertThat(auditoriumDto.getSeats().size()).isEqualTo(70);
        List<SeatDto> seatDtoList = new ArrayList<>(auditoriumDto.getSeats());
        for (SeatDto seat : seatDtoList) {
            assertThat(seat.getId()).isNotNull();
            seat.setSeatType(SeatType.COUPLE);
        }

        HttpEntity<List<SeatDto>> request = new HttpEntity<>(seatDtoList, headers);

        ResponseEntity<List<SeatDto>> response2 = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/auditorium/" + tempAuditoriumId + "/seats",
                        HttpMethod.PUT,
                        request,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        List<SeatDto> listOfUpdatedSeats  = response2.getBody();

        assertThat(listOfUpdatedSeats.size()).isEqualTo(70);
        for (SeatDto seat : listOfUpdatedSeats) {
            assertThat(seat.getId()).isNotNull();
            assertThat(seat.getRowLabel()).isNotNull();
            assertThat(seat.getSeatType()).isEqualTo(SeatType.COUPLE);
            assertThat(seat.getAuditoriumId()).isEqualTo(tempAuditoriumId);
        }
    }

    @Test
    @Order(20)
    void shouldUpdateAuditoriumWhenChangingAuditoriumData() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        String auditoriumId = "9cb20a87-dd56-4987-8e0b-7c670a0e558b";

        ResponseEntity<AuditoriumDto> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/auditorium/" + auditoriumId,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        AuditoriumDto auditoriumDto = response.getBody();

        auditoriumDto.setName("Some Name");

        HttpEntity<AuditoriumDto> putRequest = new HttpEntity<>(auditoriumDto, headers);

        ResponseEntity<AuditoriumDto> response2 = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/auditorium",
                        HttpMethod.PUT,
                        putRequest,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response2.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response2.getBody()).isNotNull();
        assertThat(response2.getBody().getName()).isEqualTo(auditoriumDto.getName());

    }

    @Test
    @Order(21)
    void shouldRemoveAuditoriumWhenGivenValidAuditoriumId() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<AuditoriumDto> request = new HttpEntity<>(tempAuditoriumDto3, headers);

        ResponseEntity<AuditoriumDto> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/auditorium",
                        HttpMethod.POST,
                        request,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(!response.getBody().getId().toString().isEmpty());

        UUID auditoriumToBeDeletedId = response.getBody().getId();

        ResponseEntity<String> response2 = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/auditorium?auditoriumId=" + auditoriumToBeDeletedId,
                        HttpMethod.DELETE,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response2.getStatusCode()).isEqualTo(HttpStatus.OK);

        ResponseEntity<String> response3 = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/auditorium/" + auditoriumToBeDeletedId,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response3.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response3.getBody()).isEqualTo("Auditorium with id " + auditoriumToBeDeletedId + " not found");
//        Add rest of auditoriums controller test methods
    }

    @Test
    @Order(22)
    void shouldGetAllSeatsFromAuditoriumWhenGivenValidAuditoriumId() {


        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        ResponseEntity<PageObject<SeatDto>> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/auditorium/" + tempAuditoriumId + "/seats",
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        PageObject<SeatDto> seatDtoPageObject = response.getBody();

        assertThat(seatDtoPageObject).isNotNull();
        assertThat(seatDtoPageObject.getPage()).isEqualTo(0);
        assertThat(seatDtoPageObject.getRowsNumber()).isEqualTo(70);
        assertThat(seatDtoPageObject.getData()).isNotNull();
        assertThat(seatDtoPageObject.getData().size()).isEqualTo(5);
        List<SeatDto> seatDtoList = seatDtoPageObject.getData();
        for (SeatDto seat : seatDtoList) {
            assertThat(seat.getId()).isNotNull();
            seat.setSeatType(SeatType.COUPLE);
        }
    }

    @Test
    @Order(23)
    void shouldRemoveAllSeatsFromAuditoriumWhenGivenValidAuditoriumId() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        ResponseEntity<AuditoriumDto> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/auditorium/" + tempAuditoriumId,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);

        AuditoriumDto auditoriumDto = response.getBody();

        assertThat(auditoriumDto).isNotNull();
        assertThat(auditoriumDto.getId()).isEqualTo(tempAuditoriumId);
        assertThat(auditoriumDto.getSeats().size()).isEqualTo(70);

        ResponseEntity<String> response2 = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/auditorium/" + tempAuditoriumId + "/seats",
                        HttpMethod.DELETE,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response2.getStatusCode()).isEqualTo(HttpStatus.OK);

        ResponseEntity<AuditoriumDto> response3 = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/auditorium/" + tempAuditoriumId,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response3.getStatusCode()).isEqualTo(HttpStatus.OK);

        AuditoriumDto auditoriumDtoWithoutSeats = response3.getBody();

        assertThat(auditoriumDtoWithoutSeats).isNotNull();
        assertThat(auditoriumDtoWithoutSeats.getId()).isEqualTo(tempAuditoriumId);
        assertThat(auditoriumDtoWithoutSeats.getSeats().size()).isEqualTo(0);
    }

    @Test
    @Order(24)
    void shouldFindAllShowtimes() {

        ResponseEntity<PageObject<ShowtimeDto>> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/showtime?size=50",
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {}
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);

        PageObject<ShowtimeDto> showtimeDtos = response.getBody();

        assertThat(showtimeDtos).isNotNull();
        assertThat(showtimeDtos.getData().size()).isEqualTo(40);
        for (ShowtimeDto showtimeDto : showtimeDtos.getData()) {
            assertThat(showtimeDto.getId()).isNotNull();
            assertThat(showtimeDto.getAuditoriumId()).isNotNull();
            assertThat(showtimeDto.getMovieId()).isNotNull();
            assertThat(showtimeDto.getCurrency()).isEqualTo("RSD");
            assertThat(showtimeDto.getPrice()).isNotNull();
            assertThat(showtimeDto.getEndTime()).isNotNull();
            assertThat(showtimeDto.getStartTime()).isNotNull();
        }
        tempShowtimeDto = showtimeDtos.getData().get(0);

    }

    @Test
    @Order(25)
    void shouldFindShowtimeWhenValidShowtimeId() {

        ResponseEntity<ShowtimeDto> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/showtime/" + tempShowtimeDto.getId(),
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        ShowtimeDto showtimeDto = response.getBody();

        assertThat(showtimeDto).isNotNull();
        assertThat(showtimeDto.getId()).isEqualTo(tempShowtimeDto.getId());
        assertThat(showtimeDto.getPrice()).isEqualTo(tempShowtimeDto.getPrice());

    }

    @Test
    @Order(26)
    void shouldGetNotFoundErrorWhenInvalidShowtimeId() {

        String showtimeId = "0dd77a39-edfa-4363-b592-0fcb41ce4e8b";

        ResponseEntity<String> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/showtime/" + showtimeId,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).isEqualTo("Showtime with id " + showtimeId + " not found");

    }

    @Test
    @Order(27)
    void shouldSaveShowtimeWhenGivenValidShowtimeData() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<ShowtimeDto> request = new HttpEntity<>(tempShowtimeDto, headers);

        ResponseEntity<ShowtimeDto> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/showtime",
                        HttpMethod.POST,
                        request,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(!response.getBody().getId().toString().isEmpty());

        ShowtimeDto savedShowtimeDto = response.getBody();

        assertThat(savedShowtimeDto.getId()).isNotNull();
        tempSavedShowtimeId = savedShowtimeDto.getId();
        assertThat(savedShowtimeDto.getStartTime()).isEqualTo(tempShowtimeDto.getStartTime());
        assertThat(savedShowtimeDto.getEndTime()).isEqualTo(tempShowtimeDto.getEndTime());
        assertThat(savedShowtimeDto.getCurrency()).isEqualTo(tempShowtimeDto.getCurrency());
        assertThat(savedShowtimeDto.getPrice()).isEqualTo(tempShowtimeDto.getPrice());
        assertThat(savedShowtimeDto.getMovieId()).isEqualTo(tempShowtimeDto.getMovieId());
        assertThat(savedShowtimeDto.getAuditoriumId()).isEqualTo(tempShowtimeDto.getAuditoriumId());
    }

    @Test
    @Order(28)
    void shouldUpdateShowtimeWhenChangingShowtimeData() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        ResponseEntity<ShowtimeDto> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/showtime/" + tempSavedShowtimeId,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        ShowtimeDto showtimeDto = response.getBody();

        showtimeDto.setPrice(BigDecimal.valueOf(1000.00));
        showtimeDto.setEndTime(showtimeDto.getEndTime().minusMinutes(3));

        HttpEntity<ShowtimeDto> putRequest = new HttpEntity<>(showtimeDto, headers);

        ResponseEntity<ShowtimeDto> response2 = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/showtime",
                        HttpMethod.PUT,
                        putRequest,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response2.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response2.getBody()).isNotNull();
        assertThat(response2.getBody().getPrice()).isEqualTo(showtimeDto.getPrice());
        assertThat(response.getBody().getEndTime()).isEqualTo(showtimeDto.getEndTime());

    }

    @Test
    @Order(29)
    void shouldRemoveShowtimeWhenGivenValidShowtimeId() {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<ShowtimeDto> request = new HttpEntity<>(tempShowtimeDto, headers);

        ResponseEntity<ShowtimeDto> response = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/showtime",
                        HttpMethod.POST,
                        request,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(!response.getBody().getId().toString().isEmpty());

        UUID showtimeToBeDeletedId = response.getBody().getId();

        ResponseEntity<String> response2 = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/showtime?showtimeId=" + showtimeToBeDeletedId,
                        HttpMethod.DELETE,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response2.getStatusCode()).isEqualTo(HttpStatus.OK);

        ResponseEntity<String> response3 = restTemplate
                .withBasicAuth(username, password)
                .exchange(
                        "/admin/showtime/" + showtimeToBeDeletedId,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>() {
                        }
                );

        assertThat(response3.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response3.getBody()).isEqualTo("Showtime with id " + showtimeToBeDeletedId + " not found");

    }

//    @Test
//    @Order(30)
//    void shouldFindAllSeats() {
//
//        ResponseEntity<PageObject<SeatDto>> response = restTemplate
//                .withBasicAuth(username, password)
//                .exchange(
//                        "/admin/seat?size=50",
//                        HttpMethod.GET,
//                        null,
//                        new ParameterizedTypeReference<>() {}
//                );
//
//        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
//
//        PageObject<SeatDto> seatDtos = response.getBody();
//
//        assertThat(seatDtos).isNotNull();
//        assertThat(seatDtos.getData().size()).isEqualTo(50);
//        for (SeatDto seatDto : seatDtos.getData()) {
//            assertThat(seatDto.getId()).isNotNull();
//            assertThat(seatDto.getAuditoriumId()).isNotNull();
//            assertThat(seatDto.getSeatNumber()).isNotNull();
//            assertThat(seatDto.getSeatType()).isNotNull();
//            assertThat(seatDto.getRowLabel()).isNotNull();
//        }
//        tempSeatDto = seatDtos.getData().get(0);
//
//    }
//
//    @Test
//    @Order(31)
//    void shouldFindSeatWhenValidSeatId() {
//
//        ResponseEntity<SeatDto> response = restTemplate
//                .withBasicAuth(username, password)
//                .exchange(
//                        "/admin/seat/" + tempSeatDto.getId(),
//                        HttpMethod.GET,
//                        null,
//                        new ParameterizedTypeReference<>() {
//                        }
//                );
//
//        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
//        assertThat(response.getBody()).isNotNull();
//
//        SeatDto seatDto = response.getBody();
//
//        assertThat(seatDto).isNotNull();
//        assertThat(seatDto.getId()).isEqualTo(tempSeatDto.getId());
//        assertThat(seatDto.getSeatNumber()).isEqualTo(tempSeatDto.getSeatNumber());
//        assertThat(seatDto.getSeatType()).isEqualTo(tempSeatDto.getSeatType());
//        assertThat(seatDto.getRowLabel()).isEqualTo(tempSeatDto.getRowLabel());
//        assertThat(seatDto.getAuditoriumId()).isEqualTo(tempSeatDto.getAuditoriumId());
//
//    }
//
//    @Test
//    @Order(26)
//    void shouldGetNotFoundErrorWhenInvalidSeatId() {
//
//        String seatId = "0dd77a39-edfa-4363-b592-0fcb41ce4e8b";
//
//        ResponseEntity<String> response = restTemplate
//                .withBasicAuth(username, password)
//                .exchange(
//                        "/admin/seat/" + seatId,
//                        HttpMethod.GET,
//                        null,
//                        new ParameterizedTypeReference<>() {
//                        }
//                );
//
//        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
//        assertThat(response.getBody()).isEqualTo("Seat with id " + seatId + " not found");
//
//    }
//
//    @Test
//    @Order(27)
//    void shouldSaveSeatWhenGivenValidSeatData() {
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//
//        HttpEntity<ShowtimeDto> request = new HttpEntity<>(tempShowtimeDto, headers);
//
//        ResponseEntity<ShowtimeDto> response = restTemplate
//                .withBasicAuth(username, password)
//                .exchange(
//                        "/admin/showtime",
//                        HttpMethod.POST,
//                        request,
//                        new ParameterizedTypeReference<>() {
//                        }
//                );
//
//        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
//        assertThat(response.getBody()).isNotNull();
//        assertThat(!response.getBody().getId().toString().isEmpty());
//
//        ShowtimeDto savedShowtimeDto = response.getBody();
//
//        assertThat(savedShowtimeDto.getId()).isNotNull();
//        tempSavedShowtimeId = savedShowtimeDto.getId();
//        assertThat(savedShowtimeDto.getStartTime()).isEqualTo(tempShowtimeDto.getStartTime());
//        assertThat(savedShowtimeDto.getEndTime()).isEqualTo(tempShowtimeDto.getEndTime());
//        assertThat(savedShowtimeDto.getCurrency()).isEqualTo(tempShowtimeDto.getCurrency());
//        assertThat(savedShowtimeDto.getPrice()).isEqualTo(tempShowtimeDto.getPrice());
//        assertThat(savedShowtimeDto.getMovieId()).isEqualTo(tempShowtimeDto.getMovieId());
//        assertThat(savedShowtimeDto.getAuditoriumId()).isEqualTo(tempShowtimeDto.getAuditoriumId());
//    }
//
//    @Test
//    @Order(28)
//    void shouldUpdateShowtimeWhenChangingShowtimeData() {
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//
//        ResponseEntity<ShowtimeDto> response = restTemplate
//                .withBasicAuth(username, password)
//                .exchange(
//                        "/admin/showtime/" + tempSavedShowtimeId,
//                        HttpMethod.GET,
//                        null,
//                        new ParameterizedTypeReference<>() {
//                        }
//                );
//
//        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
//        assertThat(response.getBody()).isNotNull();
//
//        ShowtimeDto showtimeDto = response.getBody();
//
//        showtimeDto.setPrice(BigDecimal.valueOf(1000.00));
//        showtimeDto.setEndTime(showtimeDto.getEndTime().minusMinutes(3));
//
//        HttpEntity<ShowtimeDto> putRequest = new HttpEntity<>(showtimeDto, headers);
//
//        ResponseEntity<ShowtimeDto> response2 = restTemplate
//                .withBasicAuth(username, password)
//                .exchange(
//                        "/admin/showtime",
//                        HttpMethod.PUT,
//                        putRequest,
//                        new ParameterizedTypeReference<>() {
//                        }
//                );
//
//        assertThat(response2.getStatusCode()).isEqualTo(HttpStatus.OK);
//        assertThat(response2.getBody()).isNotNull();
//        assertThat(response2.getBody().getPrice()).isEqualTo(showtimeDto.getPrice());
//        assertThat(response.getBody().getEndTime()).isEqualTo(showtimeDto.getEndTime());
//
//    }
//
//    @Test
//    @Order(29)
//    void shouldRemoveShowtimeWhenGivenValidShowtimeId() {
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//
//        HttpEntity<ShowtimeDto> request = new HttpEntity<>(tempShowtimeDto, headers);
//
//        ResponseEntity<ShowtimeDto> response = restTemplate
//                .withBasicAuth(username, password)
//                .exchange(
//                        "/admin/showtime",
//                        HttpMethod.POST,
//                        request,
//                        new ParameterizedTypeReference<>() {
//                        }
//                );
//
//        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
//        assertThat(response.getBody()).isNotNull();
//        assertThat(!response.getBody().getId().toString().isEmpty());
//
//        UUID showtimeToBeDeletedId = response.getBody().getId();
//
//        ResponseEntity<String> response2 = restTemplate
//                .withBasicAuth(username, password)
//                .exchange(
//                        "/admin/showtime?showtimeId=" + showtimeToBeDeletedId,
//                        HttpMethod.DELETE,
//                        null,
//                        new ParameterizedTypeReference<>() {
//                        }
//                );
//
//        assertThat(response2.getStatusCode()).isEqualTo(HttpStatus.OK);
//
//        ResponseEntity<String> response3 = restTemplate
//                .withBasicAuth(username, password)
//                .exchange(
//                        "/admin/showtime/" + showtimeToBeDeletedId,
//                        HttpMethod.GET,
//                        null,
//                        new ParameterizedTypeReference<>() {
//                        }
//                );
//
//        assertThat(response3.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
//        assertThat(response3.getBody()).isEqualTo("Showtime with id " + showtimeToBeDeletedId + " not found");
//
//    }

}