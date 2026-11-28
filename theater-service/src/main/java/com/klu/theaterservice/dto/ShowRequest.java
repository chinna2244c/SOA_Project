package com.klu.theaterservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;

public class ShowRequest {

    @NotNull(message = "Movie ID must be provided")
    private Long movieId;

    @NotNull(message = "Theater ID must be provided")
    private Long theaterId;

    @NotNull(message = "Screen number must be provided")
    @Min(value = 1, message = "Screen number must be at least 1")
    private Integer screenNumber;

    @NotNull(message = "Show date must be provided")
    @Schema(type = "string", format = "date", example = "2026-12-01")
    private LocalDate showDate;

    @NotNull(message = "Show time must be provided")
    @Schema(type = "string", example = "14:30:00")
    private LocalTime showTime;

    @NotNull(message = "Ticket price cannot be null")
    @Min(value = 0, message = "Ticket price cannot be negative")
    private Double ticketPrice;

    @NotNull(message = "Available seats must be specified")
    @Min(value = 0, message = "Available seats cannot be negative")
    private Integer availableSeats;

    public ShowRequest() {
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

    public Integer getScreenNumber() {
        return screenNumber;
    }

    public void setScreenNumber(Integer screenNumber) {
        this.screenNumber = screenNumber;
    }

    public LocalDate getShowDate() {
        return showDate;
    }

    public void setShowDate(LocalDate showDate) {
        this.showDate = showDate;
    }

    public LocalTime getShowTime() {
        return showTime;
    }

    public void setShowTime(LocalTime showTime) {
        this.showTime = showTime;
    }

    public Double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(Double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public Integer getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(Integer availableSeats) {
        this.availableSeats = availableSeats;
    }
}
