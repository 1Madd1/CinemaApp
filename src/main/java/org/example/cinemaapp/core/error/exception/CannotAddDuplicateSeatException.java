package org.example.cinemaapp.core.error.exception;


import org.example.cinemaapp.core.error.ErrorCodes;

public class CannotAddDuplicateSeatException extends CinemaAppException {
    public CannotAddDuplicateSeatException(String m) {
        super(ErrorCodes.CANNOT_ADD_DUPLICATE_SEAT, m);
    }
}
