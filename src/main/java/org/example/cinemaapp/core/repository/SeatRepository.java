package org.example.cinemaapp.core.repository;


import org.example.cinemaapp.core.domain.entity.Seat;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SeatRepository {
    List<Seat> findAllSeats();

    Optional<Seat> findById(UUID seatId);

    Seat saveSeat(Seat seat);

    void deleteSeat(UUID id);
}
