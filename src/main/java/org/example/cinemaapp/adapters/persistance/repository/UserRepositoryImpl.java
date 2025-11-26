package org.example.cinemaapp.adapters.persistance.repository;

import lombok.Builder;
import org.example.cinemaapp.adapters.persistance.dao.UserDao;
import org.example.cinemaapp.adapters.persistance.mapper.UserMapperDB;
import org.example.cinemaapp.adapters.persistance.repository.jpa.UserJpaRepository;
import org.example.cinemaapp.adapters.persistance.repository.paging.UserPagingAndSortingRepository;
import org.example.cinemaapp.adapters.rest.controller.UserController;
import org.example.cinemaapp.core.domain.entity.User;
import org.example.cinemaapp.core.repository.UserRepository;
import org.example.cinemaapp.core.repository.page.PageObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Builder
public class UserRepositoryImpl implements UserRepository {
    private UserJpaRepository userJpaRepository;
    private UserPagingAndSortingRepository userPagingAndSortingRepository;

    @Override
    public List<User> findAllUsers() {
        return UserMapperDB.INSTANCE.userDaoListToUserList(userJpaRepository.findAll());
    }

    @Override
    public PageObject<User> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending) {
        Sort sort = descending ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Page<UserDao> result = userPagingAndSortingRepository.findAll(PageRequest.of(page, size, sort));

        return new PageObject<>(
                UserMapperDB.INSTANCE.userDaoListToUserList(result.get().collect(Collectors.toList())),
                page, size, result.getTotalElements(), descending, sortBy);
    }

    @Override
    public Optional<User> findById(UUID userId) {
        User user = UserMapperDB.INSTANCE.userDaoToUser(userJpaRepository.findById(userId).orElse(null));
        return Optional.ofNullable(user);
    }

    @Override
    public Optional<User> findUserByEmail(String email) {
        User user = UserMapperDB.INSTANCE.userDaoToUser(userJpaRepository.findByEmail(email).orElse(null));
        return Optional.ofNullable(user);
    }

    @Override
    public User saveUser(User user) {
        UserDao userDao = UserMapperDB.INSTANCE.userToUserDao(user);
        return UserMapperDB.INSTANCE.userDaoToUser(userJpaRepository.save(userDao));
    }

    @Override
    public void deleteUser(UUID id) {
        userJpaRepository.deleteById(id);
    }
}
