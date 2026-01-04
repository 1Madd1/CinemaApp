package org.example.cinemaapp.core.usecase;


import org.example.cinemaapp.core.domain.entity.Showtime;
import org.example.cinemaapp.core.domain.entity.User;
import org.example.cinemaapp.core.repository.page.PageObject;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ShowtimeUseCase {
    /***
     *  Create and persist a showtime
     *
     * @param showtime newly created showtime
     * @return Valid showtime object with id
     */
    Showtime createShowtime(Showtime showtime);

    /***
     *  Update showtime data fields
     * @param showtime must be a valid showtime object with valid id
     * @return Updated showtime object
     */
    Showtime updateShowtime(Showtime showtime);

    /***
     *
     * @return List of all showtimes
     */
    List<Showtime> findAllShowtimes();

    /**
     *
     * @param page the current page of the resulting list of data
     * @param size the size of a single page
     * @param sortBy by what value the list should be sorted by
     * @param descending if true will sort in descending order, otherwise in ascending order
     * @return a paged and sorted list of showtimes
     */
    PageObject<Showtime> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending);


    /***
     * @param showtimeId valid showtime UUID
     * @return Showtime with provided agentId if one exists
     */
    Optional<Showtime> findShowtimeById(UUID showtimeId);

    /***
     * Delete showtime with specified id
     * @param id must be a valid
     */
    void deleteShowtime(UUID id);
}
