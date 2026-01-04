package org.example.cinemaapp.core.domain.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
    @NotBlank
    String rowLabel;
    @NotNull
    SeatType seatType;
    @NotNull
    Integer seatNumber;
    @NotNull
    Auditorium auditorium;
}
