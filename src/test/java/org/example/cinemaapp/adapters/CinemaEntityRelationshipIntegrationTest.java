package org.example.cinemaapp.adapters;

import org.example.cinemaapp.adapters.persistance.dao.AuditoriumDao;
import org.example.cinemaapp.adapters.persistance.dao.CinemaDao;
import org.example.cinemaapp.adapters.persistance.dao.SeatDao;
import org.example.cinemaapp.adapters.persistance.repository.jpa.CinemaJpaRepository;
import org.example.cinemaapp.core.domain.entity.enums.SeatType;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Integration test for Cinema -> Auditorium -> Seat entity relationships.
 * Tests that the entities can be saved with proper foreign key relationships.
 */
@DataJpaTest
@Testcontainers
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class CinemaEntityRelationshipIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test")
            .withReuse(false);

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
        registry.add("spring.jpa.hibernate.ddl-auto", () -> "create-drop");
        registry.add("spring.flyway.enabled", () -> "false");
    }

    @AfterAll
    static void tearDown() {
        if (postgres != null && postgres.isRunning()) {
            postgres.stop();
        }
    }

    @Autowired
    private CinemaJpaRepository cinemaRepository;

    @Test
    void shouldSaveCinemaWithAuditoriumsAndSeats() {
        // Given: Create a Cinema with Auditoriums and Seats
        CinemaDao cinema = new CinemaDao();
        cinema.setName("Grand Cinema");
        cinema.setAddress("123 Main Street");
        cinema.setCity("New York");
        cinema.setPhoneNumber("+1-555-1234");
        cinema.setEmail("info@grandcinema.com");
        cinema.setTotalAuditoriums(2);

        // Create first auditorium with seats
        AuditoriumDao auditorium1 = new AuditoriumDao();
        auditorium1.setName("Hall 1");
        auditorium1.setTotalSeats(100);

        // Add seats to auditorium 1
        for (int row = 1; row <= 5; row++) {
            for (int seat = 1; seat <= 10; seat++) {
                SeatDao seatDao = new SeatDao();
                seatDao.setRowLabel("Row " + row);
                seatDao.setSeatNumber(seat);
                seatDao.setSeatType(row == 1 ? SeatType.VIP : SeatType.REGULAR);
                auditorium1.addSeat(seatDao);
            }
        }

        // Create second auditorium with seats
        AuditoriumDao auditorium2 = new AuditoriumDao();
        auditorium2.setName("Hall 2");
        auditorium2.setTotalSeats(60);

        // Add seats to auditorium 2
        for (int row = 1; row <= 3; row++) {
            for (int seat = 1; seat <= 10; seat++) {
                SeatDao seatDao = new SeatDao();
                seatDao.setRowLabel("Row " + row);
                seatDao.setSeatNumber(seat);

                // Mix of seat types
                if (seat <= 2) {
                    seatDao.setSeatType(SeatType.COUPLE);
                } else if (seat == 3) {
                    seatDao.setSeatType(SeatType.DISABLED);
                } else {
                    seatDao.setSeatType(SeatType.REGULAR);
                }

                auditorium2.addSeat(seatDao);
            }
        }

        // Add auditoriums to cinema
        cinema.addAuditorium(auditorium1);
        cinema.addAuditorium(auditorium2);

        // When: Save the cinema (should cascade to auditoriums and seats)
        CinemaDao savedCinema = cinemaRepository.save(cinema);
        cinemaRepository.flush();

        // Then: Verify the cinema was saved with all relationships
        assertThat(savedCinema).isNotNull();
        assertThat(savedCinema.getId()).isNotNull();
        assertThat(savedCinema.getName()).isEqualTo("Grand Cinema");
        assertThat(savedCinema.getAddress()).isEqualTo("123 Main Street");
        assertThat(savedCinema.getCity()).isEqualTo("New York");
        assertThat(savedCinema.getPhoneNumber()).isEqualTo("+1-555-1234");
        assertThat(savedCinema.getEmail()).isEqualTo("info@grandcinema.com");
        assertThat(savedCinema.getTotalAuditoriums()).isEqualTo(2);

        // Verify auditoriums were saved
        assertThat(savedCinema.getAuditoriums()).hasSize(2);

        savedCinema.getAuditoriums().forEach(auditorium -> {
            assertThat(auditorium.getId()).isNotNull();
            assertThat(auditorium.getCinema()).isEqualTo(savedCinema);
            assertThat(auditorium.getCinema().getId()).isEqualTo(savedCinema.getId());

            // Verify seats were saved
            assertThat(auditorium.getSeats()).isNotEmpty();

            auditorium.getSeats().forEach(seat -> {
                assertThat(seat.getId()).isNotNull();
                assertThat(seat.getAuditorium()).isEqualTo(auditorium);
                assertThat(seat.getAuditorium().getId()).isEqualTo(auditorium.getId());
                assertThat(seat.getRowLabel()).isNotNull();
                assertThat(seat.getSeatNumber()).isNotNull();
                assertThat(seat.getSeatType()).isNotNull();
            });
        });

        // Verify specific auditorium details
        AuditoriumDao savedAuditorium1 = savedCinema.getAuditoriums().stream()
                .filter(a -> "Hall 1".equals(a.getName()))
                .findFirst()
                .orElseThrow();

        assertThat(savedAuditorium1.getSeats()).hasSize(50);
        assertThat(savedAuditorium1.getTotalSeats()).isEqualTo(100);

        AuditoriumDao savedAuditorium2 = savedCinema.getAuditoriums().stream()
                .filter(a -> "Hall 2".equals(a.getName()))
                .findFirst()
                .orElseThrow();

        assertThat(savedAuditorium2.getSeats()).hasSize(30);
        assertThat(savedAuditorium2.getTotalSeats()).isEqualTo(60);

        // Verify we can retrieve the cinema again from the database
        CinemaDao retrievedCinema = cinemaRepository.findById(savedCinema.getId()).orElseThrow();
        assertThat(retrievedCinema.getId()).isEqualTo(savedCinema.getId());
        assertThat(retrievedCinema.getAuditoriums()).hasSize(2);
    }

    @Test
    void shouldDeleteCinemaAndCascadeToAuditoriumsAndSeats() {
        // Given: Create and save a cinema with auditoriums and seats
        CinemaDao cinema = new CinemaDao();
        cinema.setName("Cinema To Delete");
        cinema.setAddress("456 Delete Street");
        cinema.setCity("Test City");
        cinema.setPhoneNumber("+1-555-9999");
        cinema.setEmail("delete@test.com");
        cinema.setTotalAuditoriums(1);

        AuditoriumDao auditorium = new AuditoriumDao();
        auditorium.setName("Delete Hall");
        auditorium.setTotalSeats(10);

        for (int i = 1; i <= 10; i++) {
            SeatDao seat = new SeatDao();
            seat.setRowLabel("A");
            seat.setSeatNumber(i);
            seat.setSeatType(SeatType.REGULAR);
            auditorium.addSeat(seat);
        }

        cinema.addAuditorium(auditorium);
        CinemaDao savedCinema = cinemaRepository.save(cinema);
        cinemaRepository.flush();

        // When: Delete the cinema
        cinemaRepository.delete(savedCinema);
        cinemaRepository.flush();

        // Then: Verify the cinema no longer exists
        assertThat(cinemaRepository.findById(savedCinema.getId())).isEmpty();
    }

    @Test
    void shouldUpdateCinemaAndMaintainRelationships() {
        // Given: Create and save a cinema
        CinemaDao cinema = new CinemaDao();
        cinema.setName("Update Cinema");
        cinema.setAddress("789 Update Ave");
        cinema.setCity("Update City");
        cinema.setPhoneNumber("+1-555-7777");
        cinema.setEmail("update@cinema.com");
        cinema.setTotalAuditoriums(1);

        AuditoriumDao auditorium = new AuditoriumDao();
        auditorium.setName("Update Hall");
        auditorium.setTotalSeats(5);

        for (int i = 1; i <= 5; i++) {
            SeatDao seat = new SeatDao();
            seat.setRowLabel("B");
            seat.setSeatNumber(i);
            seat.setSeatType(SeatType.REGULAR);
            auditorium.addSeat(seat);
        }

        cinema.addAuditorium(auditorium);
        CinemaDao savedCinema = cinemaRepository.save(cinema);
        cinemaRepository.flush();

        // When: Update cinema details
        savedCinema.setCity("Updated City");
        savedCinema.setPhoneNumber("+1-555-8888");
        CinemaDao updatedCinema = cinemaRepository.save(savedCinema);
        cinemaRepository.flush();

        // Then: Verify updates and relationships are maintained
        assertThat(updatedCinema.getCity()).isEqualTo("Updated City");
        assertThat(updatedCinema.getPhoneNumber()).isEqualTo("+1-555-8888");
        assertThat(updatedCinema.getAuditoriums()).hasSize(1);
        assertThat(updatedCinema.getAuditoriums().iterator().next().getSeats()).hasSize(5);
    }
}

