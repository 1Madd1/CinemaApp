package org.example.cinemaapp.core.usecase.impl;

import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.cinemaapp.core.domain.entity.Showtime;
import org.example.cinemaapp.core.repository.ShowtimeRepository;
import org.example.cinemaapp.core.usecase.ShowtimeUseCase;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
@Builder
public class ShowtimeUseCaseImpl implements ShowtimeUseCase {
    private final ShowtimeRepository showtimeRepository;

    @Override
    public Showtime createShowtime(Showtime showtime) {
        return showtimeRepository.saveShowtime(showtime);
    }

    @Override
    public Showtime updateShowtime(Showtime showtime) {
        return showtimeRepository.saveShowtime(showtime);
    }

    @Override
    public List<Showtime> findAllShowtimes() {
        return showtimeRepository.findAllShowtimes();
    }

    @Override
    public Optional<Showtime> findShowtimeById(UUID showtimeId) {
        return showtimeRepository.findById(showtimeId);
    }

    @Override
    public void deleteShowtime(UUID id) {
        showtimeRepository.deleteShowtime(id);
    }
}
