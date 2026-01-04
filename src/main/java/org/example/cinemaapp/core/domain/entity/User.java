package org.example.cinemaapp.core.domain.entity;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.cinemaapp.core.domain.entity.enums.Roles;
import org.example.cinemaapp.core.error.exception.InvalidDataException;

import java.util.UUID;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    UUID id;
    @NotBlank
    String username;
    String email;
    @NotBlank
    String firstName;
    @NotBlank
    String lastName;
    Roles userRole;
    @NotBlank
    String password;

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
}
