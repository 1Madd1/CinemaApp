package org.example.cinemaapp.adapters.rest.mapper;

import org.example.cinemaapp.adapters.rest.dto.ShowtimeDto;
import org.example.cinemaapp.core.domain.entity.Auditorium;
import org.example.cinemaapp.core.domain.entity.Movie;
import org.example.cinemaapp.core.domain.entity.Showtime;
import org.example.cinemaapp.core.domain.value.Money;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.List;
import java.util.UUID;

@Mapper
public interface ShowtimeMapperApi {

    ShowtimeMapperApi INSTANCE = Mappers.getMapper(ShowtimeMapperApi.class);

    @Named("mapMoneyToCurrency")
    default String mapMoneyToCurrency(Money price) {
        return price.getCurrency().getCurrencyCode();
    }

    @Named("mapMoneyToValue")
    default BigDecimal mapMoneyToValue(Money price) {
        return price.getAmount();
    }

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
    @Mapping(target = "price", source = "price", qualifiedByName = "mapMoneyToValue")
    @Mapping(target = "currency", source = "price", qualifiedByName = "mapMoneyToCurrency")
    ShowtimeDto showtimeToShowtimeDto(Showtime showtime);

    @Named("mapToMoney")
    default Money mapToMoney(ShowtimeDto showtimeDto) {
        return new Money(showtimeDto.getPrice(), Currency.getInstance(showtimeDto.getCurrency()));
    }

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
    @Mapping(target = "price", source = ".", qualifiedByName = "mapToMoney")
    @Mapping(source = "price", target = ".", ignore = true)
    @Mapping(source = "currency", target = ".", ignore = true)
    Showtime showtimeDtoToShowtime(ShowtimeDto showtimeDto);

    List<ShowtimeDto> showtimeListToShowtimeDtoList(List<Showtime> showtimeList);

    List<Showtime> showtimeDtoListToShowtimeList(List<ShowtimeDto> showtimeDtoList);
}
