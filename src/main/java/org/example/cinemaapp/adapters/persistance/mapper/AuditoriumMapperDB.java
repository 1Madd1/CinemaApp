package org.example.cinemaapp.adapters.persistance.mapper;

import org.example.cinemaapp.adapters.persistance.dao.AuditoriumDao;
import org.example.cinemaapp.adapters.persistance.dao.CinemaDao;
import org.example.cinemaapp.core.domain.entity.Auditorium;
import org.example.cinemaapp.core.domain.entity.Cinema;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(uses = {SeatMapperDB.class})
public interface AuditoriumMapperDB {
    AuditoriumMapperDB INSTANCE = Mappers.getMapper(AuditoriumMapperDB.class);

    AuditoriumDao auditoriumToAuditoriumDao(Auditorium auditorium);

    @Named("mapCinemaDaoToCinemaWithOnlyId")
    default Cinema mapCinemaDaoToCinemaWithOnlyId(CinemaDao cinemaDao) {
        return cinemaDao == null ? null : Cinema.builder()
                .id(cinemaDao.getId())
                .build();
    }

    @Mapping(source = "cinema", target = "cinema", qualifiedByName = "mapCinemaDaoToCinemaWithOnlyId")
    Auditorium auditoriumDaoToAuditorium(AuditoriumDao auditoriumDao);

    List<AuditoriumDao> auditoriumListToAuditoriumDaoList(List<Auditorium> auditoriumList);

    List<Auditorium> auditoriumDaoListToAuditoriumList(List<AuditoriumDao> auditoriumDaoList);
}
