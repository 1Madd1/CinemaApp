package org.example.cinemaapp.adapters.rest.dto;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.cinemaapp.adapters.persistance.dao.AuditoriumDao;
import org.example.cinemaapp.core.domain.entity.enums.Genre;
import org.example.cinemaapp.core.domain.entity.enums.SeatType;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SeatDto {
    private UUID id;
    private String rowLabel;
    private Integer seatNumber;
    private SeatType seatType;
    private UUID auditoriumId;
}
