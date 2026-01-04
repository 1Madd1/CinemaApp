package org.example.cinemaapp.adapters.rest.mapper;

import org.example.cinemaapp.adapters.rest.dto.AuditoriumDto;
import org.example.cinemaapp.core.domain.entity.Auditorium;
import org.example.cinemaapp.core.domain.entity.Cinema;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.UUID;

@Mapper(uses = {SeatMapperApi.class})
public interface AuditoriumMapperApi {

    AuditoriumMapperApi INSTANCE = Mappers.getMapper(AuditoriumMapperApi.class);

    @Named("mapCinemaToId")
    default UUID mapCinemaToId(Cinema cinema) {
        return cinema == null ? null : cinema.getId();
    }

    @Mapping(source = "cinema", target = "cinemaId", qualifiedByName = "mapCinemaToId")
    AuditoriumDto auditoriumToAuditoriumDto(Auditorium auditorium);

    @Named("mapIdToCinema")
    default Cinema mapIdToCinema(UUID cinemaId) {
        return cinemaId == null ? null : Cinema.builder()
                .id(cinemaId)
                .build();
    }

//    @Mapping(source = "cinemaId", target = "cinema", qualifiedByName = "mapIdToCinema", ignore = true)
    @Mapping(source = "cinemaId", target = "cinema", qualifiedByName = "mapIdToCinema")
    Auditorium auditoriumDtoToAuditorium(AuditoriumDto auditoriumDto);

    List<AuditoriumDto> auditoriumListToAuditoriumDtoList(List<Auditorium> auditoriumList);

    List<Auditorium> auditoriumDtoListToAuditoriumList(List<AuditoriumDto> auditoriumDtoList);
}
