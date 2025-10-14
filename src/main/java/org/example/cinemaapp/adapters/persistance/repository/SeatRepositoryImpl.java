package org.example.cinemaapp.adapters.persistance.repository;

import lombok.Builder;
import org.example.cinemaapp.adapters.persistance.dao.SeatDao;
import org.example.cinemaapp.adapters.persistance.mapper.SeatMapperDB;
import org.example.cinemaapp.adapters.persistance.repository.jpa.SeatJpaRepository;
import org.example.cinemaapp.core.domain.entity.Seat;
import org.example.cinemaapp.core.repository.SeatRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Builder
public class SeatRepositoryImpl implements SeatRepository {
    private SeatJpaRepository seatJpaRepository;

    @Override
    public List<Seat> findAllSeats() {
        return SeatMapperDB.INSTANCE.seatDaoListToSeatList(seatJpaRepository.findAll());
    }

    @Override
    public Optional<Seat> findById(UUID seatId) {
        Seat seat = SeatMapperDB.INSTANCE.seatDaoToSeat(seatJpaRepository.findById(seatId).orElse(null));
        return Optional.ofNullable(seat);
    }

    @Override
    public Seat saveSeat(Seat seat) {
        SeatDao seatDao = SeatMapperDB.INSTANCE.seatToSeatDao(seat);
        return SeatMapperDB.INSTANCE.seatDaoToSeat(seatJpaRepository.save(seatDao));
    }

    @Override
    public void deleteSeat(UUID id) {
        seatJpaRepository.deleteById(id);
    }
}
