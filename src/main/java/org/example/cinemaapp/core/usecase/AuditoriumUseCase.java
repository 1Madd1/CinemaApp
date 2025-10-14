package org.example.cinemaapp.core.usecase;


import org.example.cinemaapp.core.domain.entity.Auditorium;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AuditoriumUseCase {
    /***
     *  Create and persist an agent
     *
     * @param auditorium newly created auditorium
     * @return Valid auditorium object with id
     */
    Auditorium createAuditorium(Auditorium auditorium);

    /***
     *  Update auditorium data fields
     * @param auditorium must be a valid auditorium object with valid id
     * @return Updated auditorium object
     */
    Auditorium updateAuditorium(Auditorium auditorium);

    /***
     *
     * @return List of all auditoriums
     */
    List<Auditorium> findAllAuditoriums();


    /***
     * @param auditoriumId valid auditorium UUID
     * @return Auditorium with provided agentId if one exists
     */
    Optional<Auditorium> findAuditoriumById(UUID auditoriumId);

    /***
     * Delete auditorium with specified id
     * @param id must be a valid
     */
    void deleteAuditorium(UUID id);
}
