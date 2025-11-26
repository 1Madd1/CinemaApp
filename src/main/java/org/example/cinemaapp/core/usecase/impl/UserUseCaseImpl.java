package org.example.cinemaapp.core.usecase.impl;

import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.cinemaapp.core.domain.entity.User;
import org.example.cinemaapp.core.repository.UserRepository;
import org.example.cinemaapp.core.repository.page.PageObject;
import org.example.cinemaapp.core.usecase.UserUseCase;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
@Builder
public class UserUseCaseImpl implements UserUseCase {
    private final UserRepository userRepository;

    @Override
    public User createUser(User user) {
        return userRepository.saveUser(user);
    }

    @Override
    public User updateUser(User user) {
        return userRepository.saveUser(user);
    }

    @Override
    public List<User> findAllUsers() {
        return userRepository.findAllUsers();
    }

    @Override
    public PageObject<User> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending) {
        return userRepository.findAllPagedAndSorted(page, size, sortBy, descending);
    }

    @Override
    public Optional<User> findUserById(UUID userId) {
        return userRepository.findById(userId);
    }

    @Override
    public Optional<User> findUserByEmail(String email) {
        return userRepository.findUserByEmail(email);
    }

    @Override
    public void deleteUser(UUID id) {
        userRepository.deleteUser(id);
    }

    @Override
    public void updatePassword(String principalId, String password) {

    }
}
