package org.example.cinemaapp.core.repository;


import org.example.cinemaapp.core.domain.entity.Cinema;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CinemaRepository {
    List<Cinema> findAllCinemas();


    Optional<Cinema> findById(UUID cinemaId);

    Cinema saveCinema(Cinema cinema);

    void deleteCinema(UUID id);
}
