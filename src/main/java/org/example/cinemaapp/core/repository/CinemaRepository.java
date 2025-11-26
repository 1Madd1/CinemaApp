package org.example.cinemaapp.core.repository;


import org.example.cinemaapp.core.domain.entity.Cinema;
import org.example.cinemaapp.core.repository.page.PageObject;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CinemaRepository {
    List<Cinema> findAllCinemas();

    PageObject<Cinema> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending);

    Optional<Cinema> findById(UUID cinemaId);

    Cinema saveCinema(Cinema cinema);

    void deleteCinema(UUID id);
}
