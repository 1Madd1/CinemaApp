package org.example.cinemaapp.core.usecase;


import org.example.cinemaapp.core.domain.entity.Cinema;
import org.example.cinemaapp.core.domain.entity.Seat;
import org.example.cinemaapp.core.repository.page.PageObject;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CinemaUseCase {
    /***
     *  Create and persist an agent
     *
     * @param cinema newly created cinema
     * @return Valid cinema object with id
     */
    Cinema createCinema(Cinema cinema);

    /***
     *  Update cinema data fields
     * @param cinema must be a valid cinema object with valid id
     * @return Updated cinema object
     */
    Cinema updateCinema(Cinema cinema);

    /***
     *
     * @return List of all cinemas
     */
    List<Cinema> findAllCinemas();

    /**
     *
     * @param page the current page of the resulting list of data
     * @param size the size of a single page
     * @param sortBy by what value the list should be sorted by
     * @param descending if true will sort in descending order, otherwise in ascending order
     * @return a paged and sorted list of cinemas
     */
    PageObject<Cinema> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending);


    /***
     * @param cinemaId valid cinema UUID
     * @return Cinema with provided agentId if one exists
     */
    Optional<Cinema> findCinemaById(UUID cinemaId);

    /***
     * Delete cinema with specified id
     * @param id must be a valid
     */
    void deleteCinema(UUID id);
}
