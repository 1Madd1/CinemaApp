package org.example.cinemaapp.adapters.persistance.dao;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.cinemaapp.core.domain.entity.enums.Genre;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity(name = "movie")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MovieDao {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "movie_name")
    private String movieName;

    @Column(name = "movie_description")
    private String movieDescription;

    @Column(name = "movie_release_date")
    LocalDate movieReleaseDate;

    @Column(name = "movie_duration_in_min")
    Integer movieDurationInMin;

    @ElementCollection(targetClass = Genre.class)
    @CollectionTable(
            name = "public.movie_genres",
            joinColumns = @JoinColumn(name = "movie_id")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "genres")
    private List<Genre> genres = new ArrayList<>();
}
