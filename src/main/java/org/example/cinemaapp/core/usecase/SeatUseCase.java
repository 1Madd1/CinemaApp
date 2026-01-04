package org.example.cinemaapp.core.usecase;


import org.example.cinemaapp.core.domain.entity.Seat;
import org.example.cinemaapp.core.repository.page.PageObject;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SeatUseCase {
    /***
     *  Create and persist a seat
     *
     * @param seat newly created seat
     * @return Valid seat object with id
     */
    Seat createSeat(Seat seat);

    /***
     *  Create and persist a list of seats
     *
     * @param seatList list of newly created seats
     * @return List of valid seat objects with id
     */
    List<Seat> createSeats(List<Seat> seatList);

    /***
     *  Update seat data fields
     * @param seat must be a valid seat object with valid id
     * @return Updated seat object
     */
    Seat updateSeat(Seat seat);

    /***
     *  Update list of seats data fields
     * @param seatList must be a valid list of seats object with valid id's
     * @return List of updated seat objects
     */
    List<Seat> updateSeats(List<Seat> seatList);

    /***
     *
     * @return List of all seats
     */
    List<Seat> findAllSeats();

    /***
     * @param auditoriumId must be a valid auditorium id
     * @return List of all seats
     */
    List<Seat> findAllSeatsByAuditoriumId(UUID auditoriumId);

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

    /***
     * Delete all seats with specified auditorium id
     * @param auditoriumId must be a valid
     */
    void deleteAllSeatsByAuditoriumId(UUID auditoriumId);
}
