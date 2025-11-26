package org.example.cinemaapp.adapters.persistance.repository.paging;

import org.example.cinemaapp.adapters.persistance.dao.UserDao;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.UUID;

public interface UserPagingAndSortingRepository extends PagingAndSortingRepository<UserDao, UUID> {
}