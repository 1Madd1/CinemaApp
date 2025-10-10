package org.example.cinemaapp.core.error.exception;


import org.example.cinemaapp.core.error.ErrorCodes;

public class UserEmailAlreadyExistsException extends CinemaAppException {
    public UserEmailAlreadyExistsException(String m) {
        super(ErrorCodes.USER_EMAIL_ALREADY_EXISTS, m);
    }
}
