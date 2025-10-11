package org.example.cinemaapp.adapters.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuditoriumDto {
    private UUID id;
    private String name;
    private Integer totalSeats;
    private UUID cinemaId;
}
