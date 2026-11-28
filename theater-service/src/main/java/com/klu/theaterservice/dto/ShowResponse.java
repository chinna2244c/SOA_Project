package com.klu.theaterservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;
import java.time.LocalTime;

public class ShowResponse {

    private Long id;
    private Long movieId;
    private Long theaterId;
    private Integer screenNumber;
    @Schema(type = "string", format = "date", example = "2026-12-01")
    private LocalDate showDate;
    @Schema(type = "string", example = "14:30:00")
    private LocalTime showTime;
    private Double ticketPrice;
    private Integer availableSeats;

    public ShowResponse() {
    }

    public ShowResponse(Long id, Long movieId, Long theaterId, Integer screenNumber, LocalDate showDate, LocalTime showTime, Double ticketPrice, Integer availableSeats) {
        this.id = id;
        this.movieId = movieId;
        this.theaterId = theaterId;
        this.screenNumber = screenNumber;
        this.showDate = showDate;
        this.showTime = showTime;
        this.ticketPrice = ticketPrice;
        this.availableSeats = availableSeats;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
