package org.example.cinemaapp.core.domain.auditorium;


import org.example.cinemaapp.core.domain.entity.Auditorium;
import org.example.cinemaapp.core.domain.entity.Cinema;
import org.example.cinemaapp.core.domain.entity.Seat;
import org.example.cinemaapp.core.domain.entity.enums.SeatType;
import org.junit.jupiter.api.*;

import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.*;

public class AuditoriumDomainTest {

    @Test
    public void shouldCreateValidAuditoriumWithValidData() {
        Auditorium auditorium = new Auditorium();
        auditorium.setName("Some Auditorium");
        auditorium.setCinema(new Cinema());
        auditorium.setTotalSeats(50);
        Set<Seat> tempSeats = new HashSet<>();
        Seat tempSeat;
        for (int row = 1; row <= 5; row++) {
            for (int seat = 1; seat <= 10; seat++) {
                tempSeat = new Seat();
                tempSeat.setRowLabel("Row " + row);
                tempSeat.setSeatNumber(seat);
                tempSeat.setSeatType(row == 1 ? SeatType.VIP : SeatType.REGULAR);
                tempSeats.add(tempSeat);
            }
        }
        auditorium.setSeats(tempSeats);
        assertEquals(auditorium.getName(), "Some Auditorium");
        assertTrue(auditorium.getTotalSeats() == 50);
        assertTrue(auditorium.getSeats().size() == 50);
        assertTrue(auditorium.getCinema() != null);
        for (Seat s: auditorium.getSeats()) {
            assertTrue(s.getRowLabel() != null);
            assertTrue(!s.getRowLabel().isEmpty());
            assertTrue(s.getSeatNumber() != null);
            assertTrue(s.getSeatType() != null);
        }
    }

    @Test
    public void shouldThrowExceptionWhenInsertingAuditoriumsAboveTheLimit() {
        Auditorium auditorium = new Auditorium();
        auditorium.setName("Some Auditorium");
        auditorium.setCinema(new Cinema());
        auditorium.setTotalSeats(40);

        assertThrows(IllegalStateException.class, () -> {
            Seat tempSeat;
            for (int row = 1; row <= 5; row++) {
                for (int seat = 1; seat <= 10; seat++) {
                    tempSeat = new Seat();
                    tempSeat.setRowLabel("Row " + row);
                    tempSeat.setSeatNumber(seat);
                    tempSeat.setSeatType(row == 1 ? SeatType.VIP : SeatType.REGULAR);
                    auditorium.addSeat(tempSeat);
                }
            }
        });
    }

    @Test
    public void shouldThrowExceptionWhenInsertingSetOfAuditoriumsAboveTheLimit() {
        Auditorium auditorium = new Auditorium();
        auditorium.setName("Some Auditorium");
        auditorium.setCinema(new Cinema());
        auditorium.setTotalSeats(40);
        Set<Seat> tempSeats = new HashSet<>();
        Seat tempSeat;
        for (int row = 1; row <= 5; row++) {
            for (int seat = 1; seat <= 10; seat++) {
                tempSeat = new Seat();
                tempSeat.setRowLabel("Row " + row);
                tempSeat.setSeatNumber(seat);
                tempSeat.setSeatType(row == 1 ? SeatType.VIP : SeatType.REGULAR);
                tempSeats.add(tempSeat);
            }
        }
        assertThrows(IllegalStateException.class, () -> auditorium.setSeats(tempSeats));
    }

    @Test
    public void shouldThrowExceptionWhenTryingToModifySetOfAuditoriums() {
        Auditorium auditorium = new Auditorium();
        auditorium.setName("Some Auditorium");
        auditorium.setCinema(new Cinema());
        auditorium.setTotalSeats(40);
        auditorium.setSeats(new HashSet<>());
        assertThrows(UnsupportedOperationException.class, () -> {
            auditorium.getSeats().add(new Seat());
        });
    }

    @Test
    public void shouldThrowExceptionWhenAddingDuplicateSeat() {
        Auditorium auditorium = new Auditorium();
        auditorium.setName("Some Auditorium");
        auditorium.setCinema(new Cinema());
        auditorium.setTotalSeats(60);
        Set<Seat> tempSeats = new HashSet<>();
        Seat tempSeat;
        for (int row = 1; row <= 5; row++) {
            for (int seat = 1; seat <= 10; seat++) {
                tempSeat = new Seat();
                tempSeat.setRowLabel("Row " + row);
                tempSeat.setSeatNumber(seat);
                tempSeat.setSeatType(row == 1 ? SeatType.VIP : SeatType.REGULAR);
                tempSeats.add(tempSeat);
            }
        }
        auditorium.setSeats(tempSeats);
        Seat seat = new Seat();
        seat.setRowLabel("Row 1");
        seat.setSeatNumber(1);
        seat.setSeatType(SeatType.VIP);

        assertThrows(IllegalStateException.class, () -> {
            auditorium.addSeat(seat);
        });
        assertEquals(auditorium.getName(), "Some Auditorium");
        assertTrue(auditorium.getTotalSeats() == 60);
        assertTrue(auditorium.getSeats().size() == 50);
        assertTrue(auditorium.getCinema() != null);
    }
//
//    @Test
//    public void shouldRequireCity() {
//        assertThrows(IllegalArgumentException.class,
//                () -> new Auditorium("Mega Cineplex", "Main Street", null)
//        );
//    }
//
//    @Test
//    public void shouldCreateValidAuditorium() {
//        Auditorium c = new Auditorium("Mega Cineplex", "Main", "Nis");
//        assertEquals("Mega Cineplex", c.getName());
//    }
}

