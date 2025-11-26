package org.example.cinemaapp.adapters.rest.mapper;

import org.example.cinemaapp.adapters.rest.dto.SeatDto;
import org.example.cinemaapp.core.domain.entity.Auditorium;
import org.example.cinemaapp.core.domain.entity.Seat;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.UUID;

@Mapper
public interface SeatMapperApi {

    SeatMapperApi INSTANCE = Mappers.getMapper(SeatMapperApi.class);

    @Named("mapAuditoriumToId")
    default UUID mapAuditoriumToId(Auditorium auditorium) {
        return auditorium == null ? null : auditorium.getId();
    }

    @Mapping(source = "auditorium", target = "auditoriumId", qualifiedByName = "mapAuditoriumToId")
    SeatDto seatToSeatDto(Seat seat);

    @Named("mapIdToAuditorium")
    default Auditorium mapIdToAuditorium(UUID auditoriumId) {
        return auditoriumId == null ? null : Auditorium.builder()
                .id(auditoriumId)
                .build();
    }

    @Mapping(source = "auditoriumId", target = "auditorium", qualifiedByName = "mapIdToAuditorium")
    Seat seatDtoToSeat(SeatDto seatDto);

    List<SeatDto> seatListToSeatDtoList(List<Seat> seatList);

    List<Seat> seatDtoListToSeatList(List<SeatDto> seatDtoList);
}
