package org.example.cinemaapp.adapters.rest.exceptionhandler;

import org.example.cinemaapp.adapters.rest.dto.response.ErrorResponse;
import org.example.cinemaapp.core.error.exception.CinemaAppException;
import org.example.cinemaapp.core.error.exception.EntityAlreadyExistsException;
import org.example.cinemaapp.core.error.exception.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandler {

//    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
//    @org.springframework.web.bind.annotation.ExceptionHandler(CinemaAppException.class)
//    public ErrorResponse Exception(CinemaAppException exception) {
//        return ErrorResponse.builder()
//                .errorCode(exception.getCode())
//                .errorMessage(exception.getMessage())
//                .build();
//    }

    @org.springframework.web.bind.annotation.ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<String> handleGenericException(Exception ex) {
        return new ResponseEntity<>("An unexpected error occurred: " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(EntityNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<String> handleEntityNotFoundException(CinemaAppException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.valueOf(Integer.parseInt(ex.getCode())));
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(EntityAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<String> handleEntityAlreadyExistsException(CinemaAppException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.valueOf(Integer.parseInt(ex.getCode())));
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException ex) {
        return new ResponseEntity<>("Invalid input: " + ex.getMessage(), HttpStatus.BAD_REQUEST);
    }
}
