package org.example.cinemaapp.core.usecase.impl;

import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.cinemaapp.core.domain.entity.Seat;
import org.example.cinemaapp.core.repository.SeatRepository;
import org.example.cinemaapp.core.repository.page.PageObject;
import org.example.cinemaapp.core.usecase.SeatUseCase;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
@Builder
public class SeatUseCaseImpl implements SeatUseCase {
    private final SeatRepository seatRepository;

    @Override
    public Seat createSeat(Seat seat) {
        return seatRepository.saveSeat(seat);
    }

    @Override
    public List<Seat> createSeats(List<Seat> seatList) {
        List<Seat> newSeatList = new ArrayList<>();
        for (Seat seat : seatList) {
            newSeatList.add(seatRepository.saveSeat(seat));
        }
        return newSeatList;
    }

    @Override
    public Seat updateSeat(Seat seat) {
        return seatRepository.saveSeat(seat);
    }

    @Override
    public List<Seat> updateSeats(List<Seat> seatList) {
        List<Seat> updatedSeatList = new ArrayList<>();
        for (Seat seat : seatList) {
            updatedSeatList.add(seatRepository.saveSeat(seat));
        }
        return updatedSeatList;
    }

    @Override
    public List<Seat> findAllSeats() {
        return seatRepository.findAllSeats();
    }

    @Override
    public List<Seat> findAllSeatsByAuditoriumId(UUID auditoriumId) {
        return seatRepository.findAllSeatsByAuditoriumId(auditoriumId);
    }

    @Override
    public PageObject<Seat> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending) {
        return seatRepository.findAllPagedAndSorted(page, size, sortBy, descending);
    }

    @Override
    public PageObject<Seat> findAllPagedAndSortedByAuditoriumId(UUID auditoriumId, int page, int size, String sortBy, boolean descending) {
        return seatRepository.findAllPagedAndSortedByAuditoriumId(auditoriumId, page, size, sortBy, descending);
    }

    @Override
    public Optional<Seat> findSeatById(UUID seatId) {
        return seatRepository.findById(seatId);
    }

    @Override
    public void deleteSeat(UUID id) {
        seatRepository.deleteSeat(id);
    }

    @Override
    public void deleteAllSeatsByAuditoriumId(UUID auditoriumId) {
        seatRepository.deleteAllSeatsByAuditoriumId(auditoriumId);
    }
}
