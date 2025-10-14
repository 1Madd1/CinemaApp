package org.example.cinemaapp.core.usecase.impl;

import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.cinemaapp.core.domain.entity.Seat;
import org.example.cinemaapp.core.repository.SeatRepository;
import org.example.cinemaapp.core.usecase.SeatUseCase;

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
    public Seat updateSeat(Seat seat) {
        return seatRepository.saveSeat(seat);
    }

    @Override
    public List<Seat> findAllSeats() {
        return seatRepository.findAllSeats();
    }

    @Override
    public Optional<Seat> findSeatById(UUID seatId) {
        return seatRepository.findById(seatId);
    }

    @Override
    public void deleteSeat(UUID id) {
        seatRepository.deleteSeat(id);
    }
}
