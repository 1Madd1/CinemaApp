package org.example.cinemaapp.core.usecase.impl;

import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.cinemaapp.core.domain.entity.Movie;
import org.example.cinemaapp.core.repository.MovieRepository;
import org.example.cinemaapp.core.repository.page.PageObject;
import org.example.cinemaapp.core.usecase.MovieUseCase;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
@Builder
public class MovieUseCaseImpl implements MovieUseCase {
    private final MovieRepository movieRepository;

    @Override
    public Movie createMovie(Movie movie) {
        return movieRepository.saveMovie(movie);
    }

    @Override
    public Movie updateMovie(Movie movie) {
        return movieRepository.saveMovie(movie);
    }

    @Override
    public List<Movie> findAllMovies() {
        return movieRepository.findAllMovies();
    }

    @Override
    public PageObject<Movie> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending) {
        return movieRepository.findAllPagedAndSorted(page, size, sortBy, descending);
    }

    @Override
    public Optional<Movie> findMovieById(UUID movieId) {
        return movieRepository.findById(movieId);
    }

    @Override
    public void deleteMovie(UUID id) {
        movieRepository.deleteMovie(id);
    }
}
