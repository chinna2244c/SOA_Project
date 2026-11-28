package com.klu.bookingservice.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.klu.bookingservice.dto.BookingRequest;
import com.klu.bookingservice.dto.BookingResponse;
import com.klu.bookingservice.dto.RevenueResponse;
import com.klu.bookingservice.entity.Booking;
import com.klu.bookingservice.exception.BookingException;
import com.klu.bookingservice.exception.ResourceNotFoundException;
import com.klu.bookingservice.repository.BookingRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingServiceImpl implements BookingService {

    private static final Logger log = LoggerFactory.getLogger(BookingServiceImpl.class);

    private final BookingRepository bookingRepository;
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public BookingServiceImpl(BookingRepository bookingRepository, RestTemplate restTemplate) {
        this.bookingRepository = bookingRepository;
        this.restTemplate = restTemplate;
    }

    @Override
    @Transactional
    public BookingResponse bookTickets(BookingRequest request, String token) {
        if (request.getNumberOfTickets() == null || request.getNumberOfTickets() <= 0) {
            throw new BookingException("Ticket count must be greater than zero");
        }

        // Fetch show details from THEATER-SERVICE via Eureka
        HttpHeaders headers = new HttpHeaders();
        if (token != null && !token.isBlank()) {
            headers.set("Authorization", token);
        }
        HttpEntity<Void> entityReq = new HttpEntity<>(headers);

        String showUrl = "http://THEATER-SERVICE/api/shows/" + request.getShowId();
        ResponseEntity<String> showResponse;
        try {
            showResponse = restTemplate.exchange(showUrl, HttpMethod.GET, entityReq, String.class);
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResourceNotFoundException("Show not found with id: " + request.getShowId());
        } catch (Exception e) {
            throw new BookingException("Unable to fetch show details from Theater Service: " + e.getMessage());
        }

        JsonNode showNode;
        try {
            showNode = objectMapper.readTree(showResponse.getBody());
        } catch (Exception e) {
            throw new BookingException("Failed to parse show details from Theater Service");
        }

        int availableSeats = showNode.path("availableSeats").asInt();
        double ticketPrice = showNode.path("ticketPrice").asDouble();

        if (availableSeats < request.getNumberOfTickets()) {
            throw new BookingException("Insufficient seats available. Requested: " + request.getNumberOfTickets() + ", Available: " + availableSeats);
        }

        // Deduct seats in THEATER-SERVICE
        String updateSeatsUrl = "http://THEATER-SERVICE/api/shows/" + request.getShowId() + "/seats?seatCountChange=" + request.getNumberOfTickets();
        try {
            restTemplate.exchange(updateSeatsUrl, HttpMethod.PUT, entityReq, String.class);
        } catch (Exception e) {
            throw new BookingException("Failed to deduct seats in Theater Service: " + e.getMessage());
        }

        double totalFare = request.getNumberOfTickets() * ticketPrice;

        Booking booking = new Booking();
        booking.setUserId(request.getUserId());
        booking.setMovieId(request.getMovieId());
        booking.setTheaterId(request.getTheaterId());
        booking.setShowId(request.getShowId());
        booking.setNumberOfTickets(request.getNumberOfTickets());
        booking.setTicketPrice(ticketPrice);
        booking.setTotalFare(totalFare);
        booking.setBookingDate(LocalDateTime.now());
        booking.setBookingStatus("CONFIRMED");

        Booking savedBooking = bookingRepository.save(booking);
        return mapToResponse(savedBooking);
    }

    @Override
    public BookingResponse getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));
        return mapToResponse(booking);
    }

    @Override
    public List<BookingResponse> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<BookingResponse> getBookingHistory() {
        return bookingRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public BookingResponse cancelBooking(Long id, String token) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));

        if ("CANCELLED".equalsIgnoreCase(booking.getBookingStatus())) {
            throw new BookingException("Booking is already cancelled");
        }

        // Restore seats in THEATER-SERVICE
        HttpHeaders headers = new HttpHeaders();
        if (token != null && !token.isBlank()) {
            headers.set("Authorization", token);
        }
        HttpEntity<Void> entityReq = new HttpEntity<>(headers);

        String restoreSeatsUrl = "http://THEATER-SERVICE/api/shows/" + booking.getShowId() + "/seats?seatCountChange=" + (-booking.getNumberOfTickets());
        try {
            restTemplate.exchange(restoreSeatsUrl, HttpMethod.PUT, entityReq, String.class);
        } catch (HttpClientErrorException.NotFound e) {
            log.warn("Show {} not found while restoring seats for cancelled booking {}", booking.getShowId(), id);
        } catch (Exception e) {
            throw new BookingException("Failed to restore seats in Theater Service: " + e.getMessage());
        }

        booking.setBookingStatus("CANCELLED");
        Booking updatedBooking = bookingRepository.save(booking);
        return mapToResponse(updatedBooking);
    }

    @Override
    public RevenueResponse getManagerRevenue() {
        long totalBookings = bookingRepository.countByBookingStatus("CONFIRMED");
        Long totalTicketsLong = bookingRepository.calculateTotalTickets();
        Double totalFareDouble = bookingRepository.calculateTotalFare();

        long totalTickets = totalTicketsLong != null ? totalTicketsLong : 0L;
        double totalFare = totalFareDouble != null ? totalFareDouble : 0.0;

        return new RevenueResponse(totalBookings, totalTickets, totalFare);
    }

    private BookingResponse mapToResponse(Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getUserId(),
                booking.getMovieId(),
                booking.getTheaterId(),
                booking.getShowId(),
                booking.getNumberOfTickets(),
                booking.getTicketPrice(),
                booking.getTotalFare(),
                booking.getBookingDate(),
                booking.getBookingStatus()
        );
    }
}
