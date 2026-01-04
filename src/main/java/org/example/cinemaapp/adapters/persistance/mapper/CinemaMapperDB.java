package org.example.cinemaapp.adapters.persistance.mapper;

import org.example.cinemaapp.adapters.persistance.dao.CinemaDao;
import org.example.cinemaapp.core.domain.entity.Cinema;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(uses = {AuditoriumMapperDB.class})
public interface CinemaMapperDB {
    CinemaMapperDB INSTANCE = Mappers.getMapper(CinemaMapperDB.class);

    CinemaDao cinemaToCinemaDao(Cinema cinema);

    Cinema cinemaDaoToCinema(CinemaDao cinemaDao);

    List<CinemaDao> cinemaListToCinemaDaoList(List<Cinema> cinemaList);

    List<Cinema> cinemaDaoListToCinemaList(List<CinemaDao> cinemaDaoList);

    @AfterMapping
    default void linkAuditoriums(@MappingTarget CinemaDao cinemaDao) {
        if (cinemaDao.getAuditoriums() != null) {
            cinemaDao.getAuditoriums().forEach(a -> cinemaDao.addAuditorium(a));
        }
    }

}
