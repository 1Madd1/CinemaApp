package org.example.cinemaapp.adapters.rest.dto.response;

import lombok.Builder;
import lombok.Data;
import org.example.cinemaapp.core.error.exception.CinemaAppException;

@Data
@Builder
public class ErrorResponse {

    private String errorCode;
    private String errorMessage;

    public static ErrorResponse getInstance(CinemaAppException exception) {
        return ErrorResponse.builder()
                .errorCode(exception.getCode())
                .errorMessage(exception.getMessage())
                .build();
    }
}