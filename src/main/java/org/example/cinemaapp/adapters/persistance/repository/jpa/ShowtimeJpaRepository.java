package org.example.cinemaapp.adapters.persistance.repository.jpa;

import org.example.cinemaapp.adapters.persistance.dao.ShowtimeDao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ShowtimeJpaRepository extends JpaRepository<ShowtimeDao, UUID> {

}
