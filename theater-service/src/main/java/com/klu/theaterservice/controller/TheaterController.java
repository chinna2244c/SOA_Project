package com.klu.theaterservice.controller;

import com.klu.theaterservice.dto.TheaterRequest;
import com.klu.theaterservice.dto.TheaterResponse;
import com.klu.theaterservice.service.TheaterService;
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
@RequestMapping("/api/theaters")
@Tag(name = "Theater Management", description = "Endpoints for creating, updating, and viewing theaters")
@SecurityRequirement(name = "bearerAuth")
public class TheaterController {

    private final TheaterService theaterService;

    public TheaterController(TheaterService theaterService) {
        this.theaterService = theaterService;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_USER') or hasAuthority('ROLE_MANAGER') or hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Display all theaters")
    public ResponseEntity<List<TheaterResponse>> getAllTheaters() {
        return ResponseEntity.ok(theaterService.getAllTheaters());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_USER') or hasAuthority('ROLE_MANAGER') or hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Get theater by ID")
    public ResponseEntity<TheaterResponse> getTheaterById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(theaterService.getTheaterById(id));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Add a new theater (Admin only)")
    public ResponseEntity<TheaterResponse> addTheater(@Valid @RequestBody TheaterRequest request) {
        TheaterResponse response = theaterService.addTheater(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Update theater details (Admin only)")
    public ResponseEntity<TheaterResponse> updateTheater(@PathVariable("id") Long id, @Valid @RequestBody TheaterRequest request) {
        return ResponseEntity.ok(theaterService.updateTheater(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Delete a theater (Admin only)")
    public ResponseEntity<Void> deleteTheater(@PathVariable("id") Long id) {
        theaterService.deleteTheater(id);
        return ResponseEntity.noContent().build();
    }
}
