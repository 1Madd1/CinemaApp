package org.example.cinemaapp.core.domain.entity;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.cinemaapp.core.domain.entity.enums.Genre;
import org.example.cinemaapp.core.domain.value.Money;
import org.example.cinemaapp.core.error.exception.InvalidDataException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Showtime {
    UUID id;

    @NotNull
    Movie movie;

    @NotNull
    Auditorium auditorium;

    LocalDateTime startTime;
    LocalDateTime endTime;
    Money price;

    public void setStartTime(LocalDateTime startTime) {
        if (startTime == null) {
            throw new NullPointerException("Start time cannot be null!");
        }

        if (endTime != null) {
            if (startTime.isAfter(endTime)) {
                throw new InvalidDataException("Start time cannot be after end time!");
            }
        }

        this.startTime = startTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        if (endTime == null) {
            throw new NullPointerException("End time cannot be null!");
        }

        if (startTime != null) {
            if (endTime.isBefore(startTime)) {
                throw new InvalidDataException("End time cannot be before start time!");
            }
        }
    }

    public void setPrice(Money price) {
        if (price == null) {
            throw new NullPointerException("Price cannot be null!");
        } else if (Objects.equals(price.getAmount(), BigDecimal.valueOf(0.00))) {
            throw new InvalidDataException("Price cannot be zero!");
        } else if (price.getAmount().compareTo(BigDecimal.valueOf(0.00)) < 0) {
            throw new InvalidDataException("Price cannot be negative!");
        }
        this.price = price;
    }
}
