package org.example.cinemaapp.core.usecase;


import org.example.cinemaapp.core.domain.entity.User;
import org.example.cinemaapp.core.repository.page.PageObject;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserUseCase {
    /***
     *  Create and persist an agent
     *
     * @param user newly created user
     * @return Valid user object with id
     */
    User createUser(User user);

    /***
     *  Update user data fields
     * @param user must be a valid user object with valid id
     * @return Updated user object
     */
    User updateUser(User user);

    /***
     *
     * @return List of all users
     */
    List<User> findAllUsers();

    /**
     *
     * @param page the current page of the resulting list of data
     * @param size the size of a single page
     * @param sortBy by what value the list should be sorted by
     * @param descending if true will sort in descending order, otherwise in ascending order
     * @return a paged and sorted list of users
     */
    PageObject<User> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending);


    /***
     * @param userId valid user UUID
     * @return User with provided agentId if one exists
     */
    Optional<User> findUserById(UUID userId);

    /***
     *
     * @param email address of an existing user
     * @return User with provided email if one exists
     */
    Optional<User> findUserByEmail(String email);

    /***
     * Delete user with specified id
     * @param id must be a valid
     */
    void deleteUser(UUID id);

    /***
     * Updates the password
     * @param principalId - must be a valid principalId
     * @param password valid password string
     */
    void updatePassword(String principalId, String password);
}
