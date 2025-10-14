package org.example.cinemaapp.core.usecase;


import org.example.cinemaapp.core.domain.entity.Cinema;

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
