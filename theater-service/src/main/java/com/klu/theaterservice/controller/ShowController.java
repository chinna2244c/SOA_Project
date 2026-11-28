package com.klu.theaterservice.controller;

import com.klu.theaterservice.dto.ShowRequest;
import com.klu.theaterservice.dto.ShowResponse;
import com.klu.theaterservice.service.ShowService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shows")
@Tag(name = "Show Management", description = "Endpoints for showtimes and seat management")
@SecurityRequirement(name = "bearerAuth")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_USER') or hasAuthority('ROLE_MANAGER') or hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Display all shows")
    public ResponseEntity<List<ShowResponse>> getAllShows() {
        return ResponseEntity.ok(showService.getAllShows());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_USER') or hasAuthority('ROLE_MANAGER') or hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Get show by ID")
    public ResponseEntity<ShowResponse> getShowById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(showService.getShowById(id));
    }

    @GetMapping("/movie/{movieId}")
    @PreAuthorize("hasAuthority('ROLE_USER') or hasAuthority('ROLE_MANAGER') or hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Get shows for a specific movie")
    public ResponseEntity<List<ShowResponse>> getShowsByMovieId(@PathVariable("movieId") Long movieId) {
        return ResponseEntity.ok(showService.getShowsByMovieId(movieId));
    }

    @GetMapping("/theater/{theaterId}")
    @PreAuthorize("hasAuthority('ROLE_USER') or hasAuthority('ROLE_MANAGER') or hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Get shows for a specific theater")
    public ResponseEntity<List<ShowResponse>> getShowsByTheaterId(@PathVariable("theaterId") Long theaterId) {
        return ResponseEntity.ok(showService.getShowsByTheaterId(theaterId));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_MANAGER') or hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Add a new show (Manager/Admin)")
    public ResponseEntity<ShowResponse> addShow(@Valid @RequestBody ShowRequest request) {
        ShowResponse response = showService.addShow(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_MANAGER') or hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Update show details (Manager/Admin)")
    public ResponseEntity<ShowResponse> updateShow(@PathVariable("id") Long id, @Valid @RequestBody ShowRequest request) {
        return ResponseEntity.ok(showService.updateShow(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_MANAGER') or hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Delete a show (Manager/Admin)")
    public ResponseEntity<Void> deleteShow(@PathVariable("id") Long id) {
        showService.deleteShow(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/seats")
    @PreAuthorize("hasAuthority('ROLE_USER') or hasAuthority('ROLE_MANAGER') or hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Update available seats for a show (Internal/Booking)")
    public ResponseEntity<ShowResponse> updateAvailableSeats(
            @PathVariable("id") Long id,
            @RequestParam("seatCountChange") Integer seatCountChange
    ) {
        return ResponseEntity.ok(showService.updateAvailableSeats(id, seatCountChange));
    }
}
