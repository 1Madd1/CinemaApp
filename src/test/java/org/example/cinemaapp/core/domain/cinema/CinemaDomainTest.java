package org.example.cinemaapp.core.domain.cinema;


import org.example.cinemaapp.core.domain.entity.Auditorium;
import org.example.cinemaapp.core.domain.entity.Cinema;
import org.example.cinemaapp.core.domain.entity.Seat;
import org.example.cinemaapp.core.domain.entity.enums.SeatType;
import org.example.cinemaapp.core.error.exception.InvalidDataException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;

import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.*;

public class CinemaDomainTest {

    private static Auditorium tempAuditorium1 = new Auditorium();
    private static Auditorium tempAuditorium2 = new Auditorium();
    
    @BeforeAll
    static void setUp() {
        tempAuditorium1.setName("Hall 1");
        tempAuditorium1.setTotalSeats(100);

        // Add seats to auditorium 1
        Set<Seat> tempSeats1 = new HashSet<>();
        Seat tempSeat;
        for (int row = 1; row <= 5; row++) {
            for (int seat = 1; seat <= 10; seat++) {
                tempSeat = new Seat();
                tempSeat.setRowLabel("Row " + row);
                tempSeat.setSeatNumber(seat);
                tempSeat.setSeatType(row == 1 ? SeatType.VIP : SeatType.REGULAR);
                tempSeats1.add(tempSeat);
            }
        }
        tempAuditorium1.setSeats(tempSeats1);


        // Create second auditorium with seats
        tempAuditorium2.setName("Hall 2");
        tempAuditorium2.setTotalSeats(60);

        // Add seats to auditorium 2
        Set<Seat> tempSeats2 = new HashSet<>();
        for (int row = 1; row <= 3; row++) {
            for (int seat = 1; seat <= 10; seat++) {
                tempSeat = new Seat();
                tempSeat.setRowLabel("Row " + row);
                tempSeat.setSeatNumber(seat);

                // Mix of seat types
                if (seat <= 2) {
                    tempSeat.setSeatType(SeatType.COUPLE);
                } else if (seat == 3) {
                    tempSeat.setSeatType(SeatType.DISABLED);
                } else {
                    tempSeat.setSeatType(SeatType.REGULAR);
                }

                tempSeats2.add(tempSeat);
            }
        }

        tempAuditorium2.setSeats(tempSeats2);

        // Add auditoriums to cinema
        Set<Auditorium> tempAuditoriumSet = new HashSet<>();
        tempAuditoriumSet.add(tempAuditorium1);
        tempAuditoriumSet.add(tempAuditorium2);
    }

    @Test
    public void shouldCreateValidCinemaWithValidData() {
        Cinema cinema = new Cinema();
        cinema.setName("Some Cinema");
        cinema.setCity("Some City");
        cinema.setEmail("some@email.com");
        cinema.setAddress("Some Address");
        cinema.setTotalAuditoriums(2);
        cinema.addAuditorium(tempAuditorium1);
        cinema.addAuditorium(tempAuditorium2);
        cinema.setPhoneNumber("0653829934");
        assertEquals(cinema.getName(), "Some Cinema");
        assertEquals(cinema.getCity(), "Some City");
        assertEquals(cinema.getEmail(), "some@email.com");
        assertEquals(cinema.getAddress(), "Some Address");
        assertEquals(Integer.compare(cinema.getTotalAuditoriums(), 2), 0);
        assertEquals(cinema.getPhoneNumber(), "0653829934");
        for (Auditorium auditorium : cinema.getAuditoriums()) {
            assertTrue(!auditorium.getName().isEmpty());
            assertTrue(auditorium.getTotalSeats() > 0);
            assertTrue(auditorium.getSeats().size() > 0);
        }
    }

    @Test
    public void shouldThrowExceptionWhenInvalidEmail() {
        Cinema cinema = new Cinema();
        cinema.setName("Some Cinema");
        cinema.setCity("Some City");
        cinema.setAddress("Some Address");
        cinema.setTotalAuditoriums(2);
        cinema.setPhoneNumber("0653829934");
        assertThrows(InvalidDataException.class, () -> {
            cinema.setEmail("afafaf");
        });
        assertThrows(InvalidDataException.class, () -> {
            cinema.setEmail("121314");
        });
        assertThrows(InvalidDataException.class, () -> {
            cinema.setEmail("");
        });
        assertThrows(NullPointerException.class, () -> {
            cinema.setEmail(null);
        });
        assertThrows(InvalidDataException.class, () -> {
            cinema.setEmail("cinema@");
        });
        assertThrows(InvalidDataException.class, () -> {
            cinema.setEmail("@gmail.com");
        });
        assertThrows(InvalidDataException.class, () -> {
            cinema.setEmail("cinema@@gmail.com");
        });
        assertThrows(InvalidDataException.class, () -> {
            cinema.setEmail("cinema@gmail");
        });
        assertThrows(InvalidDataException.class, () -> {
            cinema.setEmail("cinema@.com");
        });
    }

    @Test
    public void shouldThrowExceptionWhenInvalidPhoneNumber() {
        Cinema cinema = new Cinema();
        cinema.setName("Some Cinema");
        cinema.setCity("Some City");
        cinema.setAddress("Some Address");
        cinema.setEmail("some@email.com");
        cinema.setTotalAuditoriums(2);
        assertThrows(InvalidDataException.class, () -> {
            cinema.setPhoneNumber("afafaf");
        });
        assertThrows(InvalidDataException.class, () -> {
            cinema.setPhoneNumber("");
        });
        assertThrows(NullPointerException.class, () -> {
            cinema.setPhoneNumber(null);
        });
        assertThrows(InvalidDataException.class, () -> {
            cinema.setPhoneNumber("123456");
        });
        assertThrows(InvalidDataException.class, () -> {
            cinema.setPhoneNumber("+381999123456");
        });
        assertThrows(InvalidDataException.class, () -> {
            cinema.setPhoneNumber("0701234567");
        });
        assertThrows(InvalidDataException.class, () -> {
            cinema.setPhoneNumber("+381 123 456");
        });
    }

    @Test
    public void shouldThrowExceptionWhenInsertingAuditoriumsAboveTheLimit() {
        Cinema cinema = new Cinema();
        cinema.setName("Some Cinema");
        cinema.setCity("Some City");
        cinema.setPhoneNumber("0653829934");
        cinema.setAddress("Some Address");
        cinema.setEmail("some@email.com");
        cinema.setTotalAuditoriums(2);
        assertThrows(IllegalStateException.class, () -> {
            for (int i = 0; i < cinema.getTotalAuditoriums() + 1; i++) {
                Auditorium auditorium = new Auditorium();
                auditorium.setName("Auditorium " + i);
                cinema.addAuditorium(auditorium);
            }
        });
    }

    @Test
    public void shouldThrowExceptionWhenInsertingSetOfAuditoriumsAboveTheLimit() {
        Cinema cinema = new Cinema();
        cinema.setName("Some Cinema");
        cinema.setCity("Some City");
        cinema.setPhoneNumber("0653829934");
        cinema.setAddress("Some Address");
        cinema.setEmail("some@email.com");
        cinema.setTotalAuditoriums(2);
        assertThrows(IllegalStateException.class, () -> {
            Set<Auditorium> auditoriums = new HashSet<>();
            for (int i = 0; i < cinema.getTotalAuditoriums() + 1; i++) {
                Auditorium auditorium = new Auditorium();
                auditorium.setName("Auditorium " + i);
                auditoriums.add(auditorium);
            }
            cinema.setAuditoriums(auditoriums);
        });
    }

    @Test
    public void shouldThrowExceptionWhenTryingToModifySetOfAuditoriums() {
        Cinema cinema = new Cinema();
        cinema.setTotalAuditoriums(2);
        cinema.setAuditoriums(new HashSet<>());
        assertThrows(UnsupportedOperationException.class, () -> {
            cinema.getAuditoriums().add(new Auditorium());
        });
    }
//
//    @Test
//    public void shouldRequireCity() {
//        assertThrows(IllegalArgumentException.class,
//                () -> new Cinema("Mega Cineplex", "Main Street", null)
//        );
//    }
//
//    @Test
//    public void shouldCreateValidCinema() {
//        Cinema c = new Cinema("Mega Cineplex", "Main", "Nis");
//        assertEquals("Mega Cineplex", c.getName());
//    }
}

