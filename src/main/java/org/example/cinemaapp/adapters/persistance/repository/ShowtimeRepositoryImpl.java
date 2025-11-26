package org.example.cinemaapp.adapters.persistance.repository;

import lombok.Builder;
import org.example.cinemaapp.adapters.persistance.dao.ShowtimeDao;
import org.example.cinemaapp.adapters.persistance.mapper.ShowtimeMapperDB;
import org.example.cinemaapp.adapters.persistance.repository.jpa.ShowtimeJpaRepository;
import org.example.cinemaapp.adapters.persistance.repository.paging.ShowtimePagingAndSortingRepository;
import org.example.cinemaapp.core.domain.entity.Showtime;
import org.example.cinemaapp.core.repository.ShowtimeRepository;
import org.example.cinemaapp.core.repository.page.PageObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Builder
public class ShowtimeRepositoryImpl implements ShowtimeRepository {
    private ShowtimeJpaRepository showtimeJpaRepository;
    private ShowtimePagingAndSortingRepository showtimePagingAndSortingRepository;

    @Override
    public List<Showtime> findAllShowtimes() {
        return ShowtimeMapperDB.INSTANCE.showtimeDaoListToShowtimeList(showtimeJpaRepository.findAll());
    }

    @Override
    public PageObject<Showtime> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending) {
        Sort sort = descending ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Page<ShowtimeDao> result = showtimePagingAndSortingRepository.findAll(PageRequest.of(page, size, sort));

        return new PageObject<>(
                ShowtimeMapperDB.INSTANCE.showtimeDaoListToShowtimeList(result.get().collect(Collectors.toList())),
                page, size, result.getTotalElements(), descending, sortBy);
    }

    @Override
    public Optional<Showtime> findById(UUID showtimeId) {
        Showtime showtime = ShowtimeMapperDB.INSTANCE.showtimeDaoToShowtime(showtimeJpaRepository.findById(showtimeId).orElse(null));
        return Optional.ofNullable(showtime);
    }

    @Override
    public Showtime saveShowtime(Showtime showtime) {
        ShowtimeDao showtimeDao = ShowtimeMapperDB.INSTANCE.showtimeToShowtimeDao(showtime);
        return ShowtimeMapperDB.INSTANCE.showtimeDaoToShowtime(showtimeJpaRepository.save(showtimeDao));
    }

    @Override
    public void deleteShowtime(UUID id) {
        showtimeJpaRepository.deleteById(id);
    }
}
