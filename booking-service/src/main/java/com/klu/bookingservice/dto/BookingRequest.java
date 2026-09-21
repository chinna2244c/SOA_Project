package com.klu.bookingservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class BookingRequest {

    @NotNull(message = "User ID must be provided")
    private Long userId;

    @NotNull(message = "Movie ID must be provided")
    private Long movieId;

    @NotNull(message = "Theater ID must be provided")
    private Long theaterId;

    @NotNull(message = "Show ID must be provided")
    private Long showId;

    @NotNull(message = "Number of tickets must be specified")
    @Min(value = 1, message = "Must book at least 1 ticket")
    private Integer numberOfTickets;

    public BookingRequest() {
    }

    public BookingRequest(Long userId, Long movieId, Long theaterId, Long showId, Integer numberOfTickets) {
        this.userId = userId;
        this.movieId = movieId;
        this.theaterId = theaterId;
        this.showId = showId;
        this.numberOfTickets = numberOfTickets;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getMovieId() {
        return movieId;
    }

    public void setMovieId(Long movieId) {
        this.movieId = movieId;
    }

    public Long getTheaterId() {
        return theaterId;
    }

    public void setTheaterId(Long theaterId) {
        this.theaterId = theaterId;
    }

    public Long getShowId() {
        return showId;
    }

    public void setShowId(Long showId) {
        this.showId = showId;
    }

    public Integer getNumberOfTickets() {
        return numberOfTickets;
    }

    public void setNumberOfTickets(Integer numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }
}
