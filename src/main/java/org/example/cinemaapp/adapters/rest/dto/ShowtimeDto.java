package org.example.cinemaapp.adapters.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShowtimeDto {
    private UUID id;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private BigDecimal price;
    private String currency;
    private UUID movieId;
    private UUID auditoriumId;
}
