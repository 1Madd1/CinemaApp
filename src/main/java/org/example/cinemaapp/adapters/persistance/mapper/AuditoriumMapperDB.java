package org.example.cinemaapp.adapters.persistance.mapper;

import org.example.cinemaapp.adapters.persistance.dao.AuditoriumDao;
import org.example.cinemaapp.core.domain.entity.Auditorium;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(uses = {CinemaMapperDB.class})
public interface AuditoriumMapperDB {
    AuditoriumMapperDB INSTANCE = Mappers.getMapper(AuditoriumMapperDB.class);

    AuditoriumDao auditoriumToAuditoriumDao(Auditorium auditorium);

    Auditorium auditoriumDaoToAuditorium(AuditoriumDao auditoriumDao);

    List<AuditoriumDao> auditoriumListToAuditoriumDaoList(List<Auditorium> auditoriumList);

    List<Auditorium> auditoriumDaoListToAuditoriumList(List<AuditoriumDao> auditoriumDaoList);
}
