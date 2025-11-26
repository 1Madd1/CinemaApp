package org.example.cinemaapp.adapters.persistance.repository.jpa;

import org.example.cinemaapp.adapters.persistance.dao.CinemaDao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CinemaJpaRepository extends JpaRepository<CinemaDao, UUID> {

}
