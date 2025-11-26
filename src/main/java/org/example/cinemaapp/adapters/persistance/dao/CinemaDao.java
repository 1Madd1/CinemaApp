package org.example.cinemaapp.adapters.persistance.dao;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.*;

@Entity(name = "cinema")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CinemaDao {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name", unique = true)
    private String name;

    @Column(name = "address", unique = true)
    private String address;

    @Column(name = "city")
    private String city;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "email")
    private String email;

    @Column(name = "total_auditoriums")
    private Integer totalAuditoriums;

    @OneToMany(mappedBy = "cinema", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonManagedReference
    private Set<AuditoriumDao> auditoriums = new HashSet<>();

    // Helper method to add auditorium
    public void addAuditorium(AuditoriumDao auditorium) {
        auditoriums.add(auditorium);
        auditorium.setCinema(this);
    }

    // Helper method to remove auditorium
    public void removeAuditorium(AuditoriumDao auditorium) {
        auditoriums.remove(auditorium);
        auditorium.setCinema(null);
    }

}
