package org.example.cinemaapp.adapters.persistance.dao;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity(name = "auditorium")
@Data
@ToString(exclude = {"cinema", "seats"})
@EqualsAndHashCode(exclude = {"cinema", "seats"})
public class AuditoriumDao {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name")
    private String name;

    @Column(name = "total_seats")
    private Integer totalSeats;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cinema_id")
    @JsonBackReference
    private CinemaDao cinema;

    @OneToMany(mappedBy = "auditorium", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonManagedReference
    private Set<SeatDao> seats = new HashSet<>();

    // Helper method to add seat
    public void addSeat(SeatDao seat) {
        seats.add(seat);
        seat.setAuditorium(this);
    }

    // Helper method to remove seat
    public void removeSeat(SeatDao seat) {
        seats.remove(seat);
        seat.setAuditorium(null);
    }

}
