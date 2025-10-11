package org.example.cinemaapp.adapters.rest.mapper;

import org.example.cinemaapp.adapters.rest.dto.CinemaDto;
import org.example.cinemaapp.core.domain.entity.Cinema;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface CinemaMapperApi {

    CinemaMapperApi INSTANCE = Mappers.getMapper(CinemaMapperApi.class);

    CinemaDto cinemaToCinemaDto(Cinema cinema);

    Cinema cinemaDtoToCinema(CinemaDto cinemaDto);

    List<CinemaDto> cinemaListToCinemaDtoList(List<Cinema> cinemaList);

    List<Cinema> cinemaDtoListToCinemaList(List<CinemaDto> cinemaDtoList);
}
