package com.klu.bookingservice.controller;

import com.klu.bookingservice.dto.RevenueResponse;
import com.klu.bookingservice.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/manager")
@Tag(name = "Manager Analytics", description = "Endpoints for viewing manager revenue and booking analytics")
@SecurityRequirement(name = "bearerAuth")
public class RevenueController {

    private final BookingService bookingService;

    public RevenueController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/revenue")
    @PreAuthorize("hasAuthority('ROLE_MANAGER') or hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "View total fare and revenue generated from bookings (Manager/Admin)")
    public ResponseEntity<RevenueResponse> getRevenue() {
        return ResponseEntity.ok(bookingService.getManagerRevenue());
    }
}
