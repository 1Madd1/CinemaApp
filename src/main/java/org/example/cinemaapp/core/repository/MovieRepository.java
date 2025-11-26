package org.example.cinemaapp.core.repository;


import org.example.cinemaapp.core.domain.entity.Movie;
import org.example.cinemaapp.core.repository.page.PageObject;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MovieRepository {
    List<Movie> findAllMovies();

    PageObject<Movie> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending);

    Optional<Movie> findById(UUID movieId);

    Movie saveMovie(Movie movie);

    void deleteMovie(UUID id);
}
