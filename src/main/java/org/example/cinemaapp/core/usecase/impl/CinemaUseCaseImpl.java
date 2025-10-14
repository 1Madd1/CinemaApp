package org.example.cinemaapp.core.usecase.impl;

import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.cinemaapp.core.domain.entity.Cinema;
import org.example.cinemaapp.core.repository.CinemaRepository;
import org.example.cinemaapp.core.usecase.CinemaUseCase;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
@Builder
public class CinemaUseCaseImpl implements CinemaUseCase {
    private final CinemaRepository cinemaRepository;

    @Override
    public Cinema createCinema(Cinema cinema) {
        return cinemaRepository.saveCinema(cinema);
    }

    @Override
    public Cinema updateCinema(Cinema cinema) {
        return cinemaRepository.saveCinema(cinema);
    }

    @Override
    public List<Cinema> findAllCinemas() {
        return cinemaRepository.findAllCinemas();
    }

    @Override
    public Optional<Cinema> findCinemaById(UUID cinemaId) {
        return cinemaRepository.findById(cinemaId);
    }

    @Override
    public void deleteCinema(UUID id) {
        cinemaRepository.deleteCinema(id);
    }
}
