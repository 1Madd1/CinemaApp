package org.example.cinemaapp.adapters.persistance.dao;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.cinemaapp.core.domain.entity.enums.SeatType;

import java.util.UUID;

@Entity(name = "movie")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SeatDao {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "row_label")
    private String rowLabel;

    @Column(name = "seat_number")
    private Integer seatNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "seat_type")
    private SeatType seatType;

    @ManyToOne
    private AuditoriumDao auditoriumDao;
}
