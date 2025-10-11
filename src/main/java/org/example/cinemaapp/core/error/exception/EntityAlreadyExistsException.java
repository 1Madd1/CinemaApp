package org.example.cinemaapp.core.error.exception;


import org.example.cinemaapp.core.error.ErrorCodes;

public class EntityAlreadyExistsException extends CinemaAppException {
    public EntityAlreadyExistsException(String m) {
        super(ErrorCodes.ENTITY_ALREADY_EXISTS, m);
    }
}
