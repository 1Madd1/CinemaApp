package org.example.cinemaapp.adapters.persistance.repository.jpa;

import org.example.cinemaapp.adapters.persistance.dao.SeatDao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

public interface SeatJpaRepository extends JpaRepository<SeatDao, UUID> {
    @Modifying
    @Transactional
    @Query("DELETE FROM seat s WHERE s.auditorium.id = :auditoriumId")
    void deleteAllByAuditoriumId(@Param("auditoriumId") UUID auditoriumId);
    List<SeatDao> findAllByAuditoriumId(UUID auditoriumId);
}
