package org.example.cinemaapp.adapters.persistance.repository;

import lombok.Builder;
import org.example.cinemaapp.adapters.persistance.dao.CinemaDao;
import org.example.cinemaapp.adapters.persistance.mapper.CinemaMapperDB;
import org.example.cinemaapp.adapters.persistance.repository.jpa.CinemaJpaRepository;
import org.example.cinemaapp.core.domain.entity.Cinema;
import org.example.cinemaapp.core.repository.CinemaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Builder
public class CinemaRepositoryImpl implements CinemaRepository {
    private CinemaJpaRepository cinemaJpaRepository;

    @Override
    public List<Cinema> findAllCinemas() {
        return CinemaMapperDB.INSTANCE.cinemaDaoListToCinemaList(cinemaJpaRepository.findAll());
    }

    @Override
    public Optional<Cinema> findById(UUID cinemaId) {
        Cinema cinema = CinemaMapperDB.INSTANCE.cinemaDaoToCinema(cinemaJpaRepository.findById(cinemaId).orElse(null));
        return Optional.ofNullable(cinema);
    }

    @Override
    public Cinema saveCinema(Cinema cinema) {
        CinemaDao cinemaDao = CinemaMapperDB.INSTANCE.cinemaToCinemaDao(cinema);
        return CinemaMapperDB.INSTANCE.cinemaDaoToCinema(cinemaJpaRepository.save(cinemaDao));
    }

    @Override
    public void deleteCinema(UUID id) {
        cinemaJpaRepository.deleteById(id);
    }
}
