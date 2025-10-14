package org.example.cinemaapp.core.repository;


import org.example.cinemaapp.core.domain.entity.Showtime;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ShowtimeRepository {
    List<Showtime> findAllShowtimes();

    Optional<Showtime> findById(UUID showtimeId);

    Showtime saveShowtime(Showtime showtime);

    void deleteShowtime(UUID id);
}
