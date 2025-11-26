package org.example.cinemaapp.adapters.persistance.repository;

import lombok.Builder;
import org.example.cinemaapp.adapters.persistance.dao.CinemaDao;
import org.example.cinemaapp.adapters.persistance.mapper.CinemaMapperDB;
import org.example.cinemaapp.adapters.persistance.repository.jpa.CinemaJpaRepository;
import org.example.cinemaapp.adapters.persistance.repository.paging.CinemaPagingAndSortingRepository;
import org.example.cinemaapp.core.domain.entity.Cinema;
import org.example.cinemaapp.core.repository.CinemaRepository;
import org.example.cinemaapp.core.repository.page.PageObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Builder
public class CinemaRepositoryImpl implements CinemaRepository {
    private CinemaJpaRepository cinemaJpaRepository;
    private CinemaPagingAndSortingRepository cinemaPagingAndSortingRepository;

    @Override
    public List<Cinema> findAllCinemas() {
        return CinemaMapperDB.INSTANCE.cinemaDaoListToCinemaList(cinemaJpaRepository.findAll());
    }

    @Override
    public PageObject<Cinema> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending) {
        Sort sort = descending ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Page<CinemaDao> result = cinemaPagingAndSortingRepository.findAll(PageRequest.of(page, size, sort));

        return new PageObject<>(
                CinemaMapperDB.INSTANCE.cinemaDaoListToCinemaList(result.get().collect(Collectors.toList())),
                page, size, result.getTotalElements(), descending, sortBy);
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
