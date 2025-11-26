package org.example.cinemaapp.core.repository;


import org.example.cinemaapp.core.domain.entity.Auditorium;
import org.example.cinemaapp.core.repository.page.PageObject;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AuditoriumRepository {
    List<Auditorium> findAllAuditoriums();

    PageObject<Auditorium> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending);

    Optional<Auditorium> findById(UUID auditoriumId);

    Auditorium saveAuditorium(Auditorium auditorium);

    void deleteAuditorium(UUID id);
}
