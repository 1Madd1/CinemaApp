package org.example.cinemaapp.adapters.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.cinemaapp.core.domain.entity.enums.Genre;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MovieDto {
    private UUID id;
    private String movieName;
    private String movieDescription;
    private List<Genre> movieGenres;
    private LocalDate movieReleaseDate;
    private Integer movieDurationInMin;
}
