package org.example.cinemaapp.adapters.persistance.repository;

import lombok.Builder;
import org.example.cinemaapp.adapters.persistance.dao.MovieDao;
import org.example.cinemaapp.adapters.persistance.mapper.MovieMapperDB;
import org.example.cinemaapp.adapters.persistance.repository.jpa.MovieJpaRepository;
import org.example.cinemaapp.adapters.persistance.repository.paging.MoviePagingAndSortingRepository;
import org.example.cinemaapp.core.domain.entity.Movie;
import org.example.cinemaapp.core.repository.MovieRepository;
import org.example.cinemaapp.core.repository.page.PageObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Builder
public class MovieRepositoryImpl implements MovieRepository {
    private MovieJpaRepository movieJpaRepository;
    private MoviePagingAndSortingRepository moviePagingAndSortingRepository;

    @Override
    public List<Movie> findAllMovies() {
        return MovieMapperDB.INSTANCE.movieDaoListToMovieList(movieJpaRepository.findAll());
    }

    @Override
    public PageObject<Movie> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending) {
        Sort sort = descending ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Page<MovieDao> result = moviePagingAndSortingRepository.findAll(PageRequest.of(page, size, sort));

        return new PageObject<>(
                MovieMapperDB.INSTANCE.movieDaoListToMovieList(result.get().collect(Collectors.toList())),
                page, size, result.getTotalElements(), descending, sortBy);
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
