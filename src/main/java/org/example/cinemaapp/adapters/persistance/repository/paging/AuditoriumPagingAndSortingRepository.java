package org.example.cinemaapp.adapters.persistance.repository.paging;

import org.example.cinemaapp.adapters.persistance.dao.AuditoriumDao;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.UUID;

public interface AuditoriumPagingAndSortingRepository extends PagingAndSortingRepository<AuditoriumDao, UUID> {
}