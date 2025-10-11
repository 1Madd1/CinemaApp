package org.example.cinemaapp.adapters.rest.mapper;

import org.example.cinemaapp.adapters.rest.dto.ShowtimeDto;
import org.example.cinemaapp.core.domain.entity.Auditorium;
import org.example.cinemaapp.core.domain.entity.Movie;
import org.example.cinemaapp.core.domain.entity.Showtime;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.UUID;

@Mapper
public interface ShowtimeMapperApi {

    ShowtimeMapperApi INSTANCE = Mappers.getMapper(ShowtimeMapperApi.class);

    @Named("mapMovieToId")
    default UUID mapMovieToId(Movie movie) {
        return movie == null ? null : movie.getId();
    }

    @Named("mapAuditoriumToId")
    default UUID mapAuditoriumToId(Auditorium auditorium) {
        return auditorium == null ? null : auditorium.getId();
    }

    @Mapping(source = "movie", target = "movieId", qualifiedByName = "mapMovieToId")
    @Mapping(source = "auditorium", target = "auditoriumId", qualifiedByName = "mapAuditoriumToId")
    ShowtimeDto showtimeToShowtimeDto(Showtime showtime);

    @Named("mapIdToMovie")
    default Movie mapIdToMovie(UUID movieId) {
        return Movie.builder()
                .id(movieId)
                .build();
    }

    @Named("mapIdToAuditorium")
    default Auditorium mapIdToAuditorium(UUID auditoriumId) {
        return Auditorium.builder()
                .id(auditoriumId)
                .build();
    }

    @Mapping(source = "movieId", target = "movie", qualifiedByName = "mapIdToMovie")
    @Mapping(source = "auditoriumId", target = "auditorium", qualifiedByName = "mapIdToAuditorium")
    Showtime showtimeDtoToShowtime(ShowtimeDto showtimeDto);

    List<ShowtimeDto> showtimeListToShowtimeDtoList(List<Showtime> showtimeList);

    List<Showtime> showtimeDtoListToShowtimeList(List<ShowtimeDto> showtimeDtoList);
}
