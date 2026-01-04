package org.example.cinemaapp.core.usecase;


import org.example.cinemaapp.core.domain.entity.Auditorium;
import org.example.cinemaapp.core.domain.entity.Seat;
import org.example.cinemaapp.core.repository.page.PageObject;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AuditoriumUseCase {
    /***
     *  Create and persist an auditorium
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

    /**
     *
     * @param page the current page of the resulting list of data
     * @param size the size of a single page
     * @param sortBy by what value the list should be sorted by
     * @param descending if true will sort in descending order, otherwise in ascending order
     * @return a paged and sorted list of auditoriums
     */
    PageObject<Auditorium> findAllPagedAndSorted(int page, int size, String sortBy, boolean descending);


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
