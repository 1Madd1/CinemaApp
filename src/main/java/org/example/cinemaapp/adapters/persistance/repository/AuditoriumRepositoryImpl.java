package org.example.cinemaapp.adapters.persistance.repository;

import lombok.Builder;
import org.example.cinemaapp.adapters.persistance.dao.AuditoriumDao;
import org.example.cinemaapp.adapters.persistance.mapper.AuditoriumMapperDB;
import org.example.cinemaapp.adapters.persistance.repository.jpa.AuditoriumJpaRepository;
import org.example.cinemaapp.adapters.persistance.repository.paging.AuditoriumPagingAndSortingRepository;
import org.example.cinemaapp.core.domain.entity.Auditorium;
import org.example.cinemaapp.core.repository.AuditoriumRepository;
import org.example.cinemaapp.core.repository.page.PageObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Builder
@Repository
public class AuditoriumRepositoryImpl implements AuditoriumRepository {
    private AuditoriumJpaRepository auditoriumJpaRepository;
    private AuditoriumPagingAndSortingRepository auditoriumPagingAndSortingRepository;

    @Override
    public List<Auditorium> findAllAuditoriums() {
        return AuditoriumMapperDB.INSTANCE.auditoriumDaoListToAuditoriumList(auditoriumJpaRepository.findAll());
    }

    @Override
    public PageObject<Auditorium> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending) {
        Sort sort = descending ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Page<AuditoriumDao> result = auditoriumPagingAndSortingRepository.findAll(PageRequest.of(page, size, sort));

        return new PageObject<>(
                AuditoriumMapperDB.INSTANCE.auditoriumDaoListToAuditoriumList(result.get().collect(Collectors.toList())),
                page, size, result.getTotalElements(), descending, sortBy);
    }

    @Override
    public Optional<Auditorium> findById(UUID auditoriumId) {
        Auditorium auditorium = AuditoriumMapperDB.INSTANCE.auditoriumDaoToAuditorium(auditoriumJpaRepository.findById(auditoriumId).orElse(null));
        return Optional.ofNullable(auditorium);
    }

    @Override
    public Auditorium saveAuditorium(Auditorium auditorium) {
        AuditoriumDao auditoriumDao = AuditoriumMapperDB.INSTANCE.auditoriumToAuditoriumDao(auditorium);
        return AuditoriumMapperDB.INSTANCE.auditoriumDaoToAuditorium(auditoriumJpaRepository.save(auditoriumDao));
    }

    @Override
    public void deleteAuditorium(UUID id) {
        auditoriumJpaRepository.deleteById(id);
    }
}
