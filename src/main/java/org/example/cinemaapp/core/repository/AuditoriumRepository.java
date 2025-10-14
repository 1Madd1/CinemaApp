package org.example.cinemaapp.core.repository;


import org.example.cinemaapp.core.domain.entity.Auditorium;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AuditoriumRepository {
    List<Auditorium> findAllAuditoriums();

    Optional<Auditorium> findById(UUID auditoriumId);

    Auditorium saveAuditorium(Auditorium auditorium);

    void deleteAuditorium(UUID id);
}
