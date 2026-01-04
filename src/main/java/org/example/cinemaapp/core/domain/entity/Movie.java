package org.example.cinemaapp.core.domain.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.cinemaapp.core.domain.entity.enums.Genre;

import java.time.LocalDate;
import java.util.*;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Movie {
    UUID id;
    @NotBlank
    String title;
    @NotBlank
    String description;
    @Builder.Default
    List<Genre> genres = new ArrayList<>();
    @NotNull
    LocalDate releaseDate;
    @NotNull
    Integer durationInMin;
    @NotBlank
    String posterUrl;

    public void setGenres(List<Genre> genres) {
        if (genres == null) {
            throw new NullPointerException("Genres cannot be null!");
        }

        this.genres = new ArrayList<>(EnumSet.copyOf(genres));
    }
}
