package org.example.cinemaapp.adapters.persistance.mapper;

import org.example.cinemaapp.adapters.persistance.dao.SeatDao;
import org.example.cinemaapp.core.domain.entity.Seat;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(uses = {AuditoriumMapperDB.class})
public interface SeatMapperDB {
    SeatMapperDB INSTANCE = Mappers.getMapper(SeatMapperDB.class);

    SeatDao seatToSeatDao(Seat seat);

    Seat seatDaoToSeat(SeatDao seatDao);

    List<SeatDao> seatListToSeatDaoList(List<Seat> seatList);

    List<Seat> seatDaoListToSeatList(List<SeatDao> seatDaoList);
}
