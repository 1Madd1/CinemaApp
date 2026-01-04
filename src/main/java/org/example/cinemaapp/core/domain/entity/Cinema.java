package org.example.cinemaapp.core.domain.entity;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.cinemaapp.core.error.exception.InvalidDataException;

import java.util.*;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cinema {

    UUID id;
    @NotBlank
    String name;
    @NotBlank
    String address;
    @NotBlank
    String city;
    @NotBlank
    String phoneNumber;
    String email;

    Integer totalAuditoriums;

    @Builder.Default
    Set<Auditorium> auditoriums = new HashSet<>();

    public void setEmail(String email) {
        if (email == null) {
            throw new NullPointerException("Email cannot be null!");
        } else if (email.isEmpty()) {
            throw new InvalidDataException("Email cannot be empty!");
        } else if (!email.matches("^[^@]+@[^@]+\\.[^@]+$")) {
            throw new InvalidDataException("Invalid email");
        }

        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null) {
            throw new NullPointerException("Phone number cannot be null!");
        } else if (phoneNumber.isEmpty()) {
            throw new InvalidDataException("Phone number cannot be empty!");
        } else if (!phoneNumber.matches("^(?:\\+381|0)(?:\\s|-)?(?:6\\d|1[0-9]|2[0-9]|3[0-9]|4[0-9]|5[0-9])(?:[\\s-]?\\d){6,7}$")) {
            throw new InvalidDataException("Invalid phone number");
        }

        this.phoneNumber = phoneNumber;
    }

    public void addAuditorium(Auditorium auditorium) {
        Objects.requireNonNull(auditorium, "Auditorium must not be null!");

        if (auditoriums.size() >= totalAuditoriums) {
            throw new IllegalStateException(
                    "Cannot add more than " + totalAuditoriums + " auditoriums!"
            );
        }

        auditoriums.add(auditorium);
    }

    public void setAuditoriums(Set<Auditorium> newAuditoriums) {
        Objects.requireNonNull(newAuditoriums, "Auditoriums must not be null!");

        if (auditoriums.size() + newAuditoriums.size() > totalAuditoriums) {
            throw new IllegalStateException(
                    "Auditorium limit exceeded: max=" + totalAuditoriums + "!"
            );
        }

        auditoriums.addAll(newAuditoriums);
    }

    public Set<Auditorium> getAuditoriums() {
        return Collections.unmodifiableSet(auditoriums);
    }


}
