package org.example.cinemaapp.adapters.persistance.repository.paging;

import org.example.cinemaapp.adapters.persistance.dao.MovieDao;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.UUID;

public interface MoviePagingAndSortingRepository extends PagingAndSortingRepository<MovieDao, UUID> {
}