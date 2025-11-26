package org.example.cinemaapp.adapters.persistance.mapper;

import org.example.cinemaapp.adapters.persistance.dao.AuditoriumDao;
import org.example.cinemaapp.adapters.persistance.dao.SeatDao;
import org.example.cinemaapp.core.domain.entity.Auditorium;
import org.example.cinemaapp.core.domain.entity.Seat;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SeatMapperDB {
    SeatMapperDB INSTANCE = Mappers.getMapper(SeatMapperDB.class);

    SeatDao seatToSeatDao(Seat seat);

    @Named("mapAuditoriumDaoToAuditoriumWithOnlyId")
    default Auditorium mapAuditoriumDaoToAuditoriumWithOnlyId(AuditoriumDao auditoriumDao) {
        return auditoriumDao == null ? null : Auditorium.builder()
                .id(auditoriumDao.getId())
                .build();
    }

    @Mapping(source = "auditorium", target = "auditorium", qualifiedByName = "mapAuditoriumDaoToAuditoriumWithOnlyId")
    Seat seatDaoToSeat(SeatDao seatDao);

    List<SeatDao> seatListToSeatDaoList(List<Seat> seatList);

    List<Seat> seatDaoListToSeatList(List<SeatDao> seatDaoList);
}
