package org.example.cinemaapp.adapters.persistance.repository.paging;

import org.example.cinemaapp.adapters.persistance.dao.CinemaDao;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.UUID;

public interface CinemaPagingAndSortingRepository extends PagingAndSortingRepository<CinemaDao, UUID> {
}