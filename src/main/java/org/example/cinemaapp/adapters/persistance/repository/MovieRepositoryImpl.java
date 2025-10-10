package org.example.cinemaapp.adapters.persistance.repository;

import lombok.Builder;
import org.example.cinemaapp.adapters.persistance.dao.MovieDao;
import org.example.cinemaapp.adapters.persistance.mapper.MovieMapperDB;
import org.example.cinemaapp.adapters.persistance.repository.jpa.MovieJpaRepository;
import org.example.cinemaapp.core.domain.entity.Movie;
import org.example.cinemaapp.core.repository.MovieRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Builder
public class MovieRepositoryImpl implements MovieRepository {
    private MovieJpaRepository movieJpaRepository;

    @Override
    public List<Movie> findAllMovies() {
        return MovieMapperDB.INSTANCE.movieDaoListToMovieList(movieJpaRepository.findAll());
    }

    @Override
    public Optional<Movie> findById(UUID movieId) {
        Movie movie = MovieMapperDB.INSTANCE.movieDaoToMovie(movieJpaRepository.findById(movieId).orElse(null));
        return Optional.ofNullable(movie);
    }

    @Override
    public Movie saveMovie(Movie movie) {
        MovieDao movieDao = MovieMapperDB.INSTANCE.movieToMovieDao(movie);
        return MovieMapperDB.INSTANCE.movieDaoToMovie(movieJpaRepository.save(movieDao));
    }

    @Override
    public void deleteMovie(UUID id) {
        movieJpaRepository.deleteById(id);
    }
}
