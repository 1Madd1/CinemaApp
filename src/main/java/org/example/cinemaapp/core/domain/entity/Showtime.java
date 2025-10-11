package org.example.cinemaapp.core.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.cinemaapp.core.domain.entity.enums.Genre;
import org.example.cinemaapp.core.domain.value.Money;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Showtime {
    UUID id;
    Movie movie;
    Auditorium auditorium;
    LocalDateTime startTime;
    LocalDateTime endTime;
    Money price;
}
