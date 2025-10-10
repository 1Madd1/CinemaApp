package org.example.cinemaapp.adapters.persistance.mapper;

import org.example.cinemaapp.adapters.persistance.dao.MovieDao;
import org.example.cinemaapp.core.domain.entity.Movie;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface MovieMapperDB {
    MovieMapperDB INSTANCE = Mappers.getMapper(MovieMapperDB.class);

    MovieDao movieToMovieDao(Movie movie);

    Movie movieDaoToMovie(MovieDao movieDao);

    List<MovieDao> movieListToMovieDaoList(List<Movie> movieList);

    List<Movie> movieDaoListToMovieList(List<MovieDao> movieDaoList);
}
