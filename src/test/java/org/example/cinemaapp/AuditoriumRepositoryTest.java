package org.example.cinemaapp;

import org.example.cinemaapp.adapters.persistance.dao.AuditoriumDao;
import org.example.cinemaapp.adapters.persistance.dao.CinemaDao;
import org.example.cinemaapp.adapters.persistance.repository.jpa.AuditoriumJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class AuditoriumRepositoryTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer("postgres:15.1");

    @Autowired
    AuditoriumJpaRepository auditoriumJpaRepository;

    @Test
    void connectionEstablished() {
        assertThat(postgres.isCreated()).isTrue();
        assertThat(postgres.isRunning()).isTrue();
    }

    @BeforeEach
    void setUp() {
        CinemaDao cinemaDao = new CinemaDao();
//        cinemaDao.setId(UUID.fromString("3d53d24d-2572-44ae-9d97-a199d116e1bd"));
        AuditoriumDao auditoriumDao = new AuditoriumDao();
        auditoriumDao.setName("C3Auditorium4");
        auditoriumDao.setTotalSeats(35);
        auditoriumDao.setCinema(cinemaDao);
        List<AuditoriumDao> auditoriums = List.of(auditoriumDao);
        auditoriumJpaRepository.saveAll(auditoriums);
    }

    @Test
    void shouldReturnAuditoriumById() {
        AuditoriumDao auditoriumDao = auditoriumJpaRepository.findById(UUID.fromString("82b9c04f-1581-4a7a-b201-ab48824a9b2f")).orElse(null);
        assertThat(auditoriumDao).isNotNull();
    }

}