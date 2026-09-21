package com.klu.userservice.controller;

import com.klu.userservice.dto.ManagerRequest;
import com.klu.userservice.dto.UserResponse;
import com.klu.userservice.service.UserService;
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
@RequestMapping("/api/admin")
@Tag(name = "Admin Management", description = "Admin endpoints for user and manager administration")
@SecurityRequirement(name = "bearerAuth")
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Display all users (Admin only)")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/managers")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Display all managers (Admin only)")
    public ResponseEntity<List<UserResponse>> getAllManagers() {
        return ResponseEntity.ok(userService.getAllManagers());
    }

    @PostMapping("/managers")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Create a new manager account (Admin only)")
    public ResponseEntity<UserResponse> createManager(@Valid @RequestBody ManagerRequest request) {
        UserResponse response = userService.createManager(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
