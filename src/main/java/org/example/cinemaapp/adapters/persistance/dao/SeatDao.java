package org.example.cinemaapp.adapters.persistance.dao;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import org.example.cinemaapp.core.domain.entity.enums.SeatType;

import java.util.UUID;

@Entity(name = "seat")
@Data
@ToString(exclude = "auditorium")
@EqualsAndHashCode(exclude = "auditorium")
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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auditorium_id")
    @JsonBackReference
    private AuditoriumDao auditorium;
}
