package org.example.cinemaapp.core.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.cinemaapp.core.domain.entity.enums.Genre;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Movie {
    UUID id;
    String movieName;
    String movieDescription;
    List<Genre> movieGenres;
    LocalDate movieReleaseDate;
    Integer movieDurationInMin;

}
