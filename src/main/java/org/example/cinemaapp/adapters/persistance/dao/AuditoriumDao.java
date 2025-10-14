package org.example.cinemaapp.adapters.persistance.dao;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity(name = "auditorium")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuditoriumDao {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name")
    private String name;

    @Column(name = "total_seats")
    private Integer totalSeats;

    @ManyToOne
    private CinemaDao cinema;
}
