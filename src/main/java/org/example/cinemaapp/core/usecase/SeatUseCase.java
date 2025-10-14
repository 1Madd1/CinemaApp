package org.example.cinemaapp.core.usecase;


import org.example.cinemaapp.core.domain.entity.Seat;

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
