package org.example.cinemaapp.adapters.persistance.repository.jpa;

import org.example.cinemaapp.adapters.persistance.dao.SeatDao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SeatJpaRepository extends JpaRepository<SeatDao, UUID> {

}
