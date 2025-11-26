package org.example.cinemaapp.adapters.rest.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.example.cinemaapp.adapters.rest.dto.*;
import org.example.cinemaapp.adapters.rest.mapper.*;
import org.example.cinemaapp.core.domain.entity.*;
import org.example.cinemaapp.core.repository.page.PageObject;
import org.example.cinemaapp.core.usecase.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("admin")
@RequiredArgsConstructor
public class AdminController {
    private final MovieUseCase movieUseCase;
    private final CinemaUseCase cinemaUseCase;
    private final AuditoriumUseCase auditoriumUseCase;
    private final ShowtimeUseCase showtimeUseCase;
    private final SeatUseCase seatUseCase;

    /*
       -----------------------------------------------------------------------------
        Movie APIs
     */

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

    @ApiResponse(responseCode = "200", description = "Returns a MovieDto with a given id of an existing movie.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = MovieDto.class))})
    @Operation(summary = "A GET request that returns ResponseEntity<MovieDto> via given id.")
    @GetMapping("/movie/{id}")
    public ResponseEntity<MovieDto> getMovieById(@Parameter(description = "id of an existing Movie") @PathVariable(name = "id") UUID movieId) {
        System.out.println("AdminController.getMovieById with id: " + movieId + " called");
        Optional<Movie> movie = movieUseCase.findMovieById(movieId);
        if (movie.isEmpty()) {
            System.out.println("Movie with id " + movieId + " not found");
            return null;
        }
        MovieDto movieDto = MovieMapperApi.INSTANCE.movieToMovieDto(movie.get());
        return movieDto != null ? ResponseEntity.ok(movieDto) : ResponseEntity.notFound().build();
    }

    @ApiResponse(responseCode = "200", description = "Returns a ResponseEntity object with pages of results of all movies that where searched based on given filters (page, size, sort by, descending).",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = ResponseEntity.class))})
    @Operation(summary = "A GET request that returns ResponseEntity<PageObject<MovieDto>> and takes request params page, size, sortBy and descending which are optional.")
    @GetMapping("/movie")
    public ResponseEntity<PageObject<MovieDto>> findAllPagedAndSortedMovies(@Parameter(description = "on what page to be on ") @RequestParam(defaultValue = "0") int page,
                                                       @Parameter(description = "size of a single page") @RequestParam(defaultValue = "5") int size,
                                                       @Parameter(description = "in what field the page object needs to sort by") @RequestParam(defaultValue = "id") String sortBy,
                                                       @Parameter(description = "a descending order if true, ascending order if false") @RequestParam(defaultValue = "true") boolean descending) {
        System.out.println("AdminController.findAllPagedAndSortedMovies called");
        PageObject<Movie> result = movieUseCase.findAllPagedAndSorted(page, size, sortBy, descending);

        return new ResponseEntity<>( new PageObject<>(
                MovieMapperApi.INSTANCE.movieListToMovieDtoList(result.getData()),
                page,
                size,
                result.getRowsNumber(),
                descending,
                sortBy), HttpStatus.OK);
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

    /*
       -----------------------------------------------------------------------------
        Cinema APIs
     */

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

    @ApiResponse(responseCode = "200", description = "Returns a CinemaDto with a given id of an existing cinema.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = CinemaDto.class))})
    @Operation(summary = "A GET request that returns ResponseEntity<CinemaDto> via given id.")
    @GetMapping("/cinema/{id}")
    public ResponseEntity<CinemaDto> getCinemaById(@Parameter(description = "id of an existing Cinema") @PathVariable(name = "id") UUID cinemaId) {
        System.out.println("AdminController.getCinemaById with id: " + cinemaId + " called");
        Optional<Cinema> cinema = cinemaUseCase.findCinemaById(cinemaId);
        if (cinema.isEmpty()) {
            System.out.println("Cinema with id " + cinemaId + " not found");
            return null;
        }
        CinemaDto cinemaDto = CinemaMapperApi.INSTANCE.cinemaToCinemaDto(cinema.get());
        return cinemaDto != null ? ResponseEntity.ok(cinemaDto) : ResponseEntity.notFound().build();
    }

    @ApiResponse(responseCode = "200", description = "Returns a ResponseEntity object with pages of results of all cinemas that where searched based on given filters (page, size, sort by, descending).",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = ResponseEntity.class))})
    @Operation(summary = "A GET request that returns ResponseEntity<PageObject<CinemaDto>> and takes request params page, size, sortBy and descending which are optional.")
    @GetMapping("/cinema")
    public ResponseEntity<PageObject<CinemaDto>> findAllPagedAndSortedCinemas(@Parameter(description = "on what page to be on ") @RequestParam(defaultValue = "0") int page,
                                                                            @Parameter(description = "size of a single page") @RequestParam(defaultValue = "5") int size,
                                                                            @Parameter(description = "in what field the page object needs to sort by") @RequestParam(defaultValue = "id") String sortBy,
                                                                            @Parameter(description = "a descending order if true, ascending order if false") @RequestParam(defaultValue = "true") boolean descending) {
        System.out.println("AdminController.findAllPagedAndSortedMovies called");
        PageObject<Cinema> result = cinemaUseCase.findAllPagedAndSorted(page, size, sortBy, descending);

        return new ResponseEntity<>( new PageObject<>(
                CinemaMapperApi.INSTANCE.cinemaListToCinemaDtoList(result.getData()),
                page,
                size,
                result.getRowsNumber(),
                descending,
                sortBy), HttpStatus.OK);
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

    /*
       -----------------------------------------------------------------------------
        Auditorium APIs
     */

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

    @ApiResponse(responseCode = "200", description = "Returns an AuditoriumDto with a given id of an existing auditorium.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = AuditoriumDto.class))})
    @Operation(summary = "A GET request that returns ResponseEntity<AuditoriumDto> via given id.")
    @GetMapping("/auditorium/{id}")
    public ResponseEntity<AuditoriumDto> getAuditoriumById(@Parameter(description = "id of an existing Auditorium") @PathVariable(name = "id") UUID auditoriumId) {
        System.out.println("AdminController.getCinemaById with id: " + auditoriumId + " called");
        Optional<Auditorium> auditorium = auditoriumUseCase.findAuditoriumById(auditoriumId);
        if (auditorium.isEmpty()) {
            System.out.println("Auditorium with id " + auditoriumId + " not found");
            return null;
        }
        AuditoriumDto auditoriumDto = AuditoriumMapperApi.INSTANCE.auditoriumToAuditoriumDto(auditorium.get());
        return auditoriumDto != null ? ResponseEntity.ok(auditoriumDto) : ResponseEntity.notFound().build();
    }

//    See how post, put and delete operations through /audotorium/{id}/seats should be done
    @ApiResponse(responseCode = "200", description = "Returns a ResponseEntity object with pages of results of all seats that where searched based on given auditorium id and filters (page, size, sort by, descending).",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = AuditoriumDto.class))})
    @Operation(summary = "A GET request that returns ResponseEntity<PageObject<SeatDto>> via given Auditorium id.")
    @GetMapping("/auditorium/{id}/seats")
    public ResponseEntity<PageObject<SeatDto>> getSeatsByAuditoriumId(@Parameter(description = "id of an existing Auditorium") @PathVariable(name = "id") UUID auditoriumId,
                                                                      @Parameter(description = "on what page to be on ") @RequestParam(defaultValue = "0") int page,
                                                                      @Parameter(description = "size of a single page") @RequestParam(defaultValue = "5") int size,
                                                                      @Parameter(description = "in what field the page object needs to sort by") @RequestParam(defaultValue = "rowLabel") String sortBy,
                                                                      @Parameter(description = "a descending order if true, ascending order if false") @RequestParam(defaultValue = "true") boolean descending) {
        System.out.println("AdminController.getSeatsByAuditoriumId with id: " + auditoriumId + " called");
        PageObject<Seat> result = seatUseCase.findAllPagedAndSortedByAuditoriumId(auditoriumId, page, size, sortBy, descending);

        return new ResponseEntity<>( new PageObject<>(
                SeatMapperApi.INSTANCE.seatListToSeatDtoList(result.getData()),
                page,
                size,
                result.getRowsNumber(),
                descending,
                sortBy), HttpStatus.OK);
    }

    @ApiResponse(responseCode = "200", description = "Returns a ResponseEntity object with pages of results of all auditoriums that where searched based on given filters (page, size, sort by, descending).",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = ResponseEntity.class))})
    @Operation(summary = "A GET request that returns ResponseEntity<PageObject<AuditoriumDto>> and takes request params page, size, sortBy and descending which are optional.")
    @GetMapping("/auditorium")
    public ResponseEntity<PageObject<AuditoriumDto>> findAllPagedAndSortedAuditoriums(@Parameter(description = "on what page to be on ") @RequestParam(defaultValue = "0") int page,
                                                                              @Parameter(description = "size of a single page") @RequestParam(defaultValue = "5") int size,
                                                                              @Parameter(description = "in what field the page object needs to sort by") @RequestParam(defaultValue = "id") String sortBy,
                                                                              @Parameter(description = "a descending order if true, ascending order if false") @RequestParam(defaultValue = "true") boolean descending) {
        System.out.println("AdminController.findAllPagedAndSortedAuditoriums called");
        PageObject<Auditorium> result = auditoriumUseCase.findAllPagedAndSorted(page, size, sortBy, descending);

        return new ResponseEntity<>( new PageObject<>(
                AuditoriumMapperApi.INSTANCE.auditoriumListToAuditoriumDtoList(result.getData()),
                page,
                size,
                result.getRowsNumber(),
                descending,
                sortBy), HttpStatus.OK);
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

    /*
       -----------------------------------------------------------------------------
        Showtime APIs
     */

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

    @ApiResponse(responseCode = "200", description = "Returns a ShowtimeDto with a given id of an existing showtime.",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = ShowtimeDto.class))})
    @Operation(summary = "A GET request that returns ResponseEntity<ShowtimeDto> via given id.")
    @GetMapping("/showtime/{id}")
    public ResponseEntity<ShowtimeDto> getShowtimeById(@Parameter(description = "id of an existing Showtime") @PathVariable(name = "id") UUID showtimeId) {
        System.out.println("AdminController.getShowtimeById with id: " + showtimeId + " called");
        Optional<Showtime> showtime = showtimeUseCase.findShowtimeById(showtimeId);
        if (showtime.isEmpty()) {
            System.out.println("Showtime with id " + showtimeId + " not found");
            return null;
        }
        ShowtimeDto showtimeDto = ShowtimeMapperApi.INSTANCE.showtimeToShowtimeDto(showtime.get());
        return showtimeDto != null ? ResponseEntity.ok(showtimeDto) : ResponseEntity.notFound().build();
    }

    @ApiResponse(responseCode = "200", description = "Returns a ResponseEntity object with pages of results of all showtimes that where searched based on given filters (page, size, sort by, descending).",
            content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = ResponseEntity.class))})
    @Operation(summary = "A GET request that returns ResponseEntity<PageObject<ShowtimeDto>> and takes request params page, size, sortBy and descending which are optional.")
    @GetMapping("/showtime")
    public ResponseEntity<PageObject<ShowtimeDto>> findAllPagedAndSortedShowtimes(@Parameter(description = "on what page to be on ") @RequestParam(defaultValue = "0") int page,
                                                                                      @Parameter(description = "size of a single page") @RequestParam(defaultValue = "5") int size,
                                                                                      @Parameter(description = "in what field the page object needs to sort by") @RequestParam(defaultValue = "id") String sortBy,
                                                                                      @Parameter(description = "a descending order if true, ascending order if false") @RequestParam(defaultValue = "true") boolean descending) {
        System.out.println("AdminController.findAllPagedAndSortedShowtimes called");
        PageObject<Showtime> result = showtimeUseCase.findAllPagedAndSorted(page, size, sortBy, descending);

        return new ResponseEntity<>( new PageObject<>(
                ShowtimeMapperApi.INSTANCE.showtimeListToShowtimeDtoList(result.getData()),
                page,
                size,
                result.getRowsNumber(),
                descending,
                sortBy), HttpStatus.OK);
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
