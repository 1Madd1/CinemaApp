package org.example.cinemaapp.adapters.persistance.repository.paging;

import org.example.cinemaapp.adapters.persistance.dao.ShowtimeDao;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.UUID;

public interface ShowtimePagingAndSortingRepository extends PagingAndSortingRepository<ShowtimeDao, UUID> {
}