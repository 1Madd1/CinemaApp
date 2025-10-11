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

    @Column(name = "title")
    private String title;

    @Column(name = "description")
    private String description;

    @Column(name = "release_date")
    private LocalDate releaseDate;

    @Column(name = "duration_in_min")
    private Integer durationInMin;

    @Column(name = "poster_url")
    private String posterUrl;

    @ElementCollection(targetClass = Genre.class)
    @CollectionTable(
            name = "public.movie_genres",
            joinColumns = @JoinColumn(name = "movie_id")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "genres")
    private List<Genre> genres = new ArrayList<>();
}
