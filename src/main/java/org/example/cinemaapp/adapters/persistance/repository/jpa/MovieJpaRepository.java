package org.example.cinemaapp.adapters.persistance.repository.jpa;

import org.example.cinemaapp.adapters.persistance.dao.MovieDao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MovieJpaRepository extends JpaRepository<MovieDao, UUID> {

}
