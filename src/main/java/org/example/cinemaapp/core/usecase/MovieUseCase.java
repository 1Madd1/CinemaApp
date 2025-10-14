package org.example.cinemaapp.core.usecase;


import org.example.cinemaapp.core.domain.entity.Movie;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MovieUseCase {
    /***
     *  Create and persist an agent
     *
     * @param movie newly created movie
     * @return Valid movie object with id
     */
    Movie createMovie(Movie movie);

    /***
     *  Update movie data fields
     * @param movie must be a valid movie object with valid id
     * @return Updated movie object
     */
    Movie updateMovie(Movie movie);

    /***
     *
     * @return List of all movies
     */
    List<Movie> findAllMovies();


    /***
     * @param movieId valid movie UUID
     * @return Movie with provided agentId if one exists
     */
    Optional<Movie> findMovieById(UUID movieId);

    /***
     * Delete movie with specified id
     * @param id must be a valid
     */
    void deleteMovie(UUID id);
}
