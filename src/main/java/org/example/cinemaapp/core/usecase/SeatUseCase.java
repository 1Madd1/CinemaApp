package org.example.cinemaapp.core.usecase;


import org.example.cinemaapp.core.domain.entity.Seat;
import org.example.cinemaapp.core.domain.entity.Showtime;
import org.example.cinemaapp.core.repository.page.PageObject;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SeatUseCase {
    /***
     *  Create and persist an agent
     *
     * @param seat newly created seat
     * @return Valid seat object with id
     */
    Seat createSeat(Seat seat);

    /***
     *  Update seat data fields
     * @param seat must be a valid seat object with valid id
     * @return Updated seat object
     */
    Seat updateSeat(Seat seat);

    /***
     *
     * @return List of all seats
     */
    List<Seat> findAllSeats();

    /**
     *
     * @param page the current page of the resulting list of data
     * @param size the size of a single page
     * @param sortBy by what value the list should be sorted by
     * @param descending if true will sort in descending order, otherwise in ascending order
     * @return a paged and sorted list of seats
     */
    PageObject<Seat> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending);

    /**
     *
     * @param page the current page of the resulting list of data
     * @param size the size of a single page
     * @param sortBy by what value the list should be sorted by
     * @param descending if true will sort in descending order, otherwise in ascending order
     * @return a paged and sorted list of seats
     */
    PageObject<Seat> findAllPagedAndSortedByAuditoriumId(UUID auditoriumId, int page, int size, String sortBy, boolean descending);


    /***
     * @param seatId valid seat UUID
     * @return Seat with provided agentId if one exists
     */
    Optional<Seat> findSeatById(UUID seatId);

    /***
     * Delete seat with specified id
     * @param id must be a valid
     */
    void deleteSeat(UUID id);
}
