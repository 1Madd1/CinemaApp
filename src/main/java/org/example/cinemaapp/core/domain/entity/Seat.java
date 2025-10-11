package org.example.cinemaapp.core.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.cinemaapp.core.domain.entity.enums.Genre;
import org.example.cinemaapp.core.domain.entity.enums.SeatType;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Seat {
    UUID id;
    String rowLabel;
    SeatType seatType;
    Integer seatNumber;
    Auditorium auditorium;
}
