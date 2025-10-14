package org.example.cinemaapp.adapters.rest.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.example.cinemaapp.adapters.rest.dto.AuditoriumDto;
import org.example.cinemaapp.adapters.rest.dto.CinemaDto;
import org.example.cinemaapp.adapters.rest.dto.MovieDto;
import org.example.cinemaapp.adapters.rest.dto.ShowtimeDto;
import org.example.cinemaapp.adapters.rest.mapper.AuditoriumMapperApi;
import org.example.cinemaapp.adapters.rest.mapper.CinemaMapperApi;
import org.example.cinemaapp.adapters.rest.mapper.MovieMapperApi;
import org.example.cinemaapp.adapters.rest.mapper.ShowtimeMapperApi;
import org.example.cinemaapp.core.domain.entity.Auditorium;
import org.example.cinemaapp.core.domain.entity.Cinema;
import org.example.cinemaapp.core.domain.entity.Movie;
import org.example.cinemaapp.core.domain.entity.Showtime;
import org.example.cinemaapp.core.usecase.AuditoriumUseCase;
import org.example.cinemaapp.core.usecase.CinemaUseCase;
import org.example.cinemaapp.core.usecase.MovieUseCase;
import org.example.cinemaapp.core.usecase.ShowtimeUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("admin")
@RequiredArgsConstructor
public class AdminController {
    private final MovieUseCase movieUseCase;
    private final CinemaUseCase cinemaUseCase;
    private final AuditoriumUseCase auditoriumUseCase;
    private final ShowtimeUseCase showtimeUseCase;

    @ApiResponse(responseCode = "200", description = "Returns a MovieDto after creating a new Movie via given MovieDto as a request body.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = MovieDto.class))})
    @Operation(summary = "A POST request that returns ResponseEntity<MovieDto> after creating a new Movie via given MovieDto as a request body.")
    @PostMapping("/movie")
    public ResponseEntity<MovieDto> createMovie(@Parameter(description = "a MovieDto with all necessary information without an id") @RequestBody MovieDto movieDto) {
        System.out.println("AdminController.createMovie called - " + movieDto);

        Movie createdMovie = movieUseCase.createMovie(MovieMapperApi.INSTANCE.movieDtoToMovie(movieDto));
        return new ResponseEntity<>(MovieMapperApi.INSTANCE.movieToMovieDto(createdMovie), HttpStatus.OK);
    }

    @ApiResponse(responseCode = "200", description = "Returns a MovieDto after updating existing Movie via given MovieDto as a request body.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = MovieDto.class))})
    @Operation(summary = "A PUT request that returns ResponseEntity<MovieDto> after updating existing Movie via given MovieDto as a request body.")
    @PutMapping("/movie")
    public ResponseEntity<MovieDto> updateMovie(@Parameter(description = "a MovieDto with all necessary information and with an id of an existing Movie") @RequestBody MovieDto movieDto) {
        System.out.println("AdminController.updateMovie called - " + movieDto);

        Movie updatedMovie = movieUseCase.updateMovie(MovieMapperApi.INSTANCE.movieDtoToMovie(movieDto));
        return new ResponseEntity<>(MovieMapperApi.INSTANCE.movieToMovieDto(updatedMovie), HttpStatus.OK);
    }

    @ApiResponse(responseCode = "200", description = "Returns a ResponseEntity object with Http status OK if deleting a Movie with given id was successful.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = ResponseEntity.class))})
    @Operation(summary = "A DELETE request that removes a Movie via given id of an existing Movie and returns OK if delete was successful.")
    @DeleteMapping("/movie")
    public ResponseEntity<?> deleteMovieById(@Parameter(description = "id of an existing Movie") @RequestParam UUID movieId) {
        System.out.println("MovieController.deleteMovieById called for movieId - " + movieId);
        movieUseCase.deleteMovie(movieId);
        return movieUseCase.findMovieById(movieId).isEmpty() ? ResponseEntity.ok().build() : new ResponseEntity<>(HttpStatus.valueOf(409));
    }

    @ApiResponse(responseCode = "200", description = "Returns a CinemaDto after creating a new Cinema via given CinemaDto as a request body.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = CinemaDto.class))})
    @Operation(summary = "A POST request that returns ResponseEntity<CinemaDto> after creating a new Cinema via given CinemaDto as a request body.")
    @PostMapping("/cinema")
    public ResponseEntity<CinemaDto> createCinema(@Parameter(description = "a CinemaDto with all necessary information without an id") @RequestBody CinemaDto cinemaDto) {
        System.out.println("AdminController.createCinema called - " + cinemaDto);

        Cinema createdCinema = cinemaUseCase.createCinema(CinemaMapperApi.INSTANCE.cinemaDtoToCinema(cinemaDto));
        return new ResponseEntity<>(CinemaMapperApi.INSTANCE.cinemaToCinemaDto(createdCinema), HttpStatus.OK);
    }

    @ApiResponse(responseCode = "200", description = "Returns a CinemaDto after updating existing Cinema via given CinemaDto as a request body.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = CinemaDto.class))})
    @Operation(summary = "A PUT request that returns ResponseEntity<CinemaDto> after updating existing Cinema via given CinemaDto as a request body.")
    @PutMapping("/cinema")
    public ResponseEntity<CinemaDto> updateCinema(@Parameter(description = "a CinemaDto with all necessary information and with an id of an existing Cinema") @RequestBody CinemaDto cinemaDto) {
        System.out.println("AdminController.updateCinema called - " + cinemaDto);

        Cinema updatedCinema = cinemaUseCase.updateCinema(CinemaMapperApi.INSTANCE.cinemaDtoToCinema(cinemaDto));
        return new ResponseEntity<>(CinemaMapperApi.INSTANCE.cinemaToCinemaDto(updatedCinema), HttpStatus.OK);
    }

    @ApiResponse(responseCode = "200", description = "Returns a ResponseEntity object with Http status OK if deleting a Cinema with given id was successful.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = ResponseEntity.class))})
    @Operation(summary = "A DELETE request that removes a Cinema via given id of an existing Cinema and returns OK if delete was successful.")
    @DeleteMapping("/cinema")
    public ResponseEntity<?> deleteCinemaById(@Parameter(description = "id of an existing Cinema") @RequestParam UUID cinemaId) {
        System.out.println("CinemaController.deleteCinemaById called for cinemaId - " + cinemaId);
        cinemaUseCase.deleteCinema(cinemaId);
        return cinemaUseCase.findCinemaById(cinemaId).isEmpty() ? ResponseEntity.ok().build() : new ResponseEntity<>(HttpStatus.valueOf(409));
    }

    @ApiResponse(responseCode = "200", description = "Returns an AuditoriumDto after creating a new Auditorium via given AuditoriumDto as a request body.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = AuditoriumDto.class))})
    @Operation(summary = "A POST request that returns ResponseEntity<AuditoriumDto> after creating a new Auditorium via given AuditoriumDto as a request body.")
    @PostMapping("/auditorium")
    public ResponseEntity<AuditoriumDto> createAuditorium(@Parameter(description = "a AuditoriumDto with all necessary information without an id") @RequestBody AuditoriumDto auditoriumDto) {
        System.out.println("AdminController.createAuditorium called - " + auditoriumDto);

        Auditorium createdAuditorium = auditoriumUseCase.createAuditorium(AuditoriumMapperApi.INSTANCE.auditoriumDtoToAuditorium(auditoriumDto));
        return new ResponseEntity<>(AuditoriumMapperApi.INSTANCE.auditoriumToAuditoriumDto(createdAuditorium), HttpStatus.OK);
    }

    @ApiResponse(responseCode = "200", description = "Returns an AuditoriumDto after updating existing Auditorium via given AuditoriumDto as a request body.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = AuditoriumDto.class))})
    @Operation(summary = "A PUT request that returns ResponseEntity<AuditoriumDto> after updating existing Auditorium via given AuditoriumDto as a request body.")
    @PutMapping("/auditorium")
    public ResponseEntity<AuditoriumDto> updateAuditorium(@Parameter(description = "a AuditoriumDto with all necessary information and with an id of an existing Auditorium") @RequestBody AuditoriumDto auditoriumDto) {
        System.out.println("AdminController.updateAuditorium called - " + auditoriumDto);

        Auditorium updatedAuditorium = auditoriumUseCase.updateAuditorium(AuditoriumMapperApi.INSTANCE.auditoriumDtoToAuditorium(auditoriumDto));
        return new ResponseEntity<>(AuditoriumMapperApi.INSTANCE.auditoriumToAuditoriumDto(updatedAuditorium), HttpStatus.OK);
    }

    @ApiResponse(responseCode = "200", description = "Returns a ResponseEntity object with Http status OK if deleting an Auditorium with given id was successful.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = ResponseEntity.class))})
    @Operation(summary = "A DELETE request that removes an Auditorium via given id of an existing Auditorium and returns OK if delete was successful.")
    @DeleteMapping("/auditorium")
    public ResponseEntity<?> deleteAuditoriumById(@Parameter(description = "id of an existing Auditorium") @RequestParam UUID auditoriumId) {
        System.out.println("AuditoriumController.deleteAuditoriumById called for auditoriumId - " + auditoriumId);
        auditoriumUseCase.deleteAuditorium(auditoriumId);
        return auditoriumUseCase.findAuditoriumById(auditoriumId).isEmpty() ? ResponseEntity.ok().build() : new ResponseEntity<>(HttpStatus.valueOf(409));
    }

    @ApiResponse(responseCode = "200", description = "Returns a ShowtimeDto after creating a new Showtime via given ShowtimeDto as a request body.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = ShowtimeDto.class))})
    @Operation(summary = "A POST request that returns ResponseEntity<ShowtimeDto> after creating a new Showtime via given ShowtimeDto as a request body.")
    @PostMapping("/showtime")
    public ResponseEntity<ShowtimeDto> createShowtime(@Parameter(description = "a ShowtimeDto with all necessary information without an id") @RequestBody ShowtimeDto showtimeDto) {
        System.out.println("AdminController.createShowtime called - " + showtimeDto);

        Showtime createdShowtime = showtimeUseCase.createShowtime(ShowtimeMapperApi.INSTANCE.showtimeDtoToShowtime(showtimeDto));
        return new ResponseEntity<>(ShowtimeMapperApi.INSTANCE.showtimeToShowtimeDto(createdShowtime), HttpStatus.OK);
    }

    @ApiResponse(responseCode = "200", description = "Returns a ShowtimeDto after updating existing Showtime via given ShowtimeDto as a request body.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = ShowtimeDto.class))})
    @Operation(summary = "A PUT request that returns ResponseEntity<ShowtimeDto> after updating existing Showtime via given ShowtimeDto as a request body.")
    @PutMapping("/showtime")
    public ResponseEntity<ShowtimeDto> updateShowtime(@Parameter(description = "a ShowtimeDto with all necessary information and with an id of an existing Showtime") @RequestBody ShowtimeDto showtimeDto) {
        System.out.println("AdminController.updateShowtime called - " + showtimeDto);

        Showtime updatedShowtime = showtimeUseCase.updateShowtime(ShowtimeMapperApi.INSTANCE.showtimeDtoToShowtime(showtimeDto));
        return new ResponseEntity<>(ShowtimeMapperApi.INSTANCE.showtimeToShowtimeDto(updatedShowtime), HttpStatus.OK);
    }

    @ApiResponse(responseCode = "200", description = "Returns a ResponseEntity object with Http status OK if deleting a Showtime with given id was successful.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = ResponseEntity.class))})
    @Operation(summary = "A DELETE request that removes a Showtime via given id of an existing Showtime and returns OK if delete was successful.")
    @DeleteMapping("/showtime")
    public ResponseEntity<?> deleteShowtimeById(@Parameter(description = "id of an existing Showtime") @RequestParam UUID showtimeId) {
        System.out.println("ShowtimeController.deleteShowtimeById called for showtimeId - " + showtimeId);
        showtimeUseCase.deleteShowtime(showtimeId);
        return showtimeUseCase.findShowtimeById(showtimeId).isEmpty() ? ResponseEntity.ok().build() : new ResponseEntity<>(HttpStatus.valueOf(409));
    }
    
}
