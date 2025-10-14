package org.example.cinemaapp.adapters.persistance.repository.jpa;

import org.example.cinemaapp.adapters.persistance.dao.AuditoriumDao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AuditoriumJpaRepository extends JpaRepository<AuditoriumDao, UUID> {

}
