package org.example.cinemaapp.core.repository;


import org.example.cinemaapp.core.domain.entity.Showtime;
import org.example.cinemaapp.core.repository.page.PageObject;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ShowtimeRepository {
    List<Showtime> findAllShowtimes();

    PageObject<Showtime> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending);

    Optional<Showtime> findById(UUID showtimeId);

    Showtime saveShowtime(Showtime showtime);

    void deleteShowtime(UUID id);
}
