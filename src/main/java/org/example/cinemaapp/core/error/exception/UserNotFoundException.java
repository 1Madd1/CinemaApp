package org.example.cinemaapp.core.error.exception;


import org.example.cinemaapp.core.error.ErrorCodes;

public class UserNotFoundException extends CinemaAppException {
    public UserNotFoundException(String m) {
        super(ErrorCodes.USER_NOT_FOUND, m);
    }
}
