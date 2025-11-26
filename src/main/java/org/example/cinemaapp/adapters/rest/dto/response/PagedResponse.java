package org.example.cinemaapp.adapters.rest.dto.response;

import lombok.Builder;
import lombok.Data;
import org.example.cinemaapp.core.error.exception.CinemaAppException;

import java.util.List;

@Data
@Builder
public class PagedResponse<T> {
    private List<T> content;
    private int page;
    private int size;
    private long totalElements;
    private int totalPages;
}