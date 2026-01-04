package org.example.cinemaapp.core.domain.entity;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.*;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Auditorium {
    UUID id;
    @NotBlank
    String name;
    Integer totalSeats;
    Cinema cinema;

    @Builder.Default
    Set<Seat> seats = new HashSet<>();

    public void addSeat(Seat seat) {
        Objects.requireNonNull(seat, "Seat must not be null!");

        if (seats.size() >= totalSeats) {
            throw new IllegalStateException(
                    "Cannot add more than " + totalSeats + " seats!"
            );
        }

        if (seats.contains(seat)) {
            throw new IllegalStateException(
                    "Cannot add a duplicate seat!"
            );
        }

        seats.add(seat);
    }

    public void setSeats(Set<Seat> newSeats) {
        Objects.requireNonNull(newSeats, "Seats must not be null!");

        if (seats.size() + newSeats.size() > totalSeats) {
            throw new IllegalStateException(
                    "Seat limit exceeded: max=" + totalSeats + "!"
            );
        }

        seats.addAll(newSeats);
    }

    public Set<Seat> getSeats() {
        return Collections.unmodifiableSet(seats);
    }
}
