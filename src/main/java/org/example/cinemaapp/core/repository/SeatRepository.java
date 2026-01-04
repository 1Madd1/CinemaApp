package org.example.cinemaapp.core.repository;


import org.example.cinemaapp.core.domain.entity.Seat;
import org.example.cinemaapp.core.repository.page.PageObject;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SeatRepository {
    List<Seat> findAllSeats();

    List<Seat> findAllSeatsByAuditoriumId(UUID auditoriumId);

    PageObject<Seat> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending);

    PageObject<Seat> findAllPagedAndSortedByAuditoriumId(UUID auditoriumId, int page, int size, String sortBy, boolean descending);

    Optional<Seat> findById(UUID seatId);

    Seat saveSeat(Seat seat);

    void deleteSeat(UUID id);

    void deleteAllSeatsByAuditoriumId(UUID auditoriumId);
}
