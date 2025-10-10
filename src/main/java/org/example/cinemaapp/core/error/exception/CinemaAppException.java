package org.example.cinemaapp.core.error.exception;

import lombok.Getter;

@Getter
public class CinemaAppException extends RuntimeException {
    private final String code;
    private final String message;

    public CinemaAppException(String c, String m) {
        super(m);
        this.code = c;
        this.message = m;
    }
}
