package org.example.cinemaapp.adapters.rest.mapper;

import org.example.cinemaapp.adapters.rest.dto.MovieDto;
import org.example.cinemaapp.core.domain.entity.Movie;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface MovieMapperApi {

    MovieMapperApi INSTANCE = Mappers.getMapper(MovieMapperApi.class);

    MovieDto movieToMovieDto(Movie movie);

    Movie movieDtoToMovie(MovieDto movieDto);

    List<MovieDto> movieListToMovieDtoList(List<Movie> movieList);

    List<Movie> movieDtoListToMovieList(List<MovieDto> movieDtoList);
}
