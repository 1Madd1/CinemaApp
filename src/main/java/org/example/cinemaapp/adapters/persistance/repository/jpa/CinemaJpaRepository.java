package org.example.cinemaapp.adapters.persistance.repository.jpa;

import org.example.cinemaapp.adapters.persistance.dao.CinemaDao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CinemaJpaRepository extends JpaRepository<CinemaDao, UUID> {

}
