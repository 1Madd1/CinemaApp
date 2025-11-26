package org.example.cinemaapp.adapters.persistance.repository.paging;

import org.example.cinemaapp.adapters.persistance.dao.SeatDao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.UUID;

public interface SeatPagingAndSortingRepository extends PagingAndSortingRepository<SeatDao, UUID> {
    Page<SeatDao> findAllByAuditoriumId(UUID auditoriumId, Pageable pageable);
}