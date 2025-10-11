package org.example.cinemaapp.core.error.exception;


import org.example.cinemaapp.core.error.ErrorCodes;

public class EntityNotFoundException extends CinemaAppException {
    public EntityNotFoundException(String m) {
        super(ErrorCodes.ENTITY_NOT_FOUND, m);
    }
}
