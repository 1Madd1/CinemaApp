package org.example.cinemaapp.adapters.persistance.repository;

import lombok.Builder;
import org.example.cinemaapp.adapters.persistance.dao.SeatDao;
import org.example.cinemaapp.adapters.persistance.mapper.SeatMapperDB;
import org.example.cinemaapp.adapters.persistance.repository.jpa.SeatJpaRepository;
import org.example.cinemaapp.adapters.persistance.repository.paging.SeatPagingAndSortingRepository;
import org.example.cinemaapp.core.domain.entity.Seat;
import org.example.cinemaapp.core.repository.SeatRepository;
import org.example.cinemaapp.core.repository.page.PageObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Builder
public class SeatRepositoryImpl implements SeatRepository {
    private SeatJpaRepository seatJpaRepository;
    private SeatPagingAndSortingRepository seatPagingAndSortingRepository;

    @Override
    public List<Seat> findAllSeats() {
        return SeatMapperDB.INSTANCE.seatDaoListToSeatList(seatJpaRepository.findAll());
    }

    @Override
    public List<Seat> findAllSeatsByAuditoriumId(UUID auditoriumId) {
        return SeatMapperDB.INSTANCE.seatDaoListToSeatList(seatJpaRepository.findAllByAuditoriumId(auditoriumId));
    }

    @Override
    public PageObject<Seat> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending) {
        Sort sort = descending ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Page<SeatDao> result = seatPagingAndSortingRepository.findAll(PageRequest.of(page, size, sort));

        return new PageObject<>(
                SeatMapperDB.INSTANCE.seatDaoListToSeatList(result.get().collect(Collectors.toList())),
                page, size, result.getTotalElements(), descending, sortBy);
    }

    @Override
    public PageObject<Seat> findAllPagedAndSortedByAuditoriumId(UUID auditoriumId, int page, int size, String sortBy, boolean descending) {
        Sort sort = descending ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Page<SeatDao> result = seatPagingAndSortingRepository.findAllByAuditoriumId(auditoriumId, PageRequest.of(page, size, sort));

        return new PageObject<>(
                SeatMapperDB.INSTANCE.seatDaoListToSeatList(result.get().collect(Collectors.toList())),
                page, size, result.getTotalElements(), descending, sortBy);
    }

    @Override
    public Optional<Seat> findById(UUID seatId) {
        Seat seat = SeatMapperDB.INSTANCE.seatDaoToSeat(seatJpaRepository.findById(seatId).orElse(null));
        return Optional.ofNullable(seat);
    }

    @Override
    public Seat saveSeat(Seat seat) {
        SeatDao seatDao = SeatMapperDB.INSTANCE.seatToSeatDao(seat);
        return SeatMapperDB.INSTANCE.seatDaoToSeat(seatJpaRepository.save(seatDao));
    }

    @Override
    public void deleteSeat(UUID id) {
        seatJpaRepository.deleteById(id);
    }

    @Override
    public void deleteAllSeatsByAuditoriumId(UUID auditoriumId) {
        seatJpaRepository.deleteAllByAuditoriumId(auditoriumId);
    }
}
