package org.example.cinemaapp.core.repository;


import org.example.cinemaapp.core.domain.entity.User;
import org.example.cinemaapp.core.repository.page.PageObject;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    List<User> findAllUsers();

    PageObject<User> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending);


    Optional<User> findById(UUID userId);

    Optional<User> findUserByEmail(String email);

    User saveUser(User user);

    void deleteUser(UUID id);
}
