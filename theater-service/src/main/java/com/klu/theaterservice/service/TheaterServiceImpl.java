package com.klu.theaterservice.service;

import com.klu.theaterservice.dto.TheaterRequest;
import com.klu.theaterservice.dto.TheaterResponse;
import com.klu.theaterservice.entity.Theater;
import com.klu.theaterservice.exception.ResourceNotFoundException;
import com.klu.theaterservice.repository.TheaterRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TheaterServiceImpl implements TheaterService {

    private final TheaterRepository theaterRepository;

    public TheaterServiceImpl(TheaterRepository theaterRepository) {
        this.theaterRepository = theaterRepository;
    }

    @Override
    public List<TheaterResponse> getAllTheaters() {
        return theaterRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public TheaterResponse getTheaterById(Long id) {
        Theater theater = theaterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Theater not found with id: " + id));
        return mapToResponse(theater);
    }

    @Override
    @Transactional
    public TheaterResponse addTheater(TheaterRequest request) {
        Theater theater = new Theater();
        mapRequestToEntity(request, theater);
        Theater saved = theaterRepository.save(theater);
        return mapToResponse(saved);
    }

    @Override
    @Transactional
    public TheaterResponse updateTheater(Long id, TheaterRequest request) {
        Theater theater = theaterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Theater not found with id: " + id));
        mapRequestToEntity(request, theater);
        Theater updated = theaterRepository.save(theater);
        return mapToResponse(updated);
    }

    @Override
    @Transactional
    public void deleteTheater(Long id) {
        Theater theater = theaterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Theater not found with id: " + id));
        theaterRepository.delete(theater);
    }

    private void mapRequestToEntity(TheaterRequest request, Theater theater) {
        theater.setName(request.getName());
        theater.setAddress(request.getAddress());
        theater.setCity(request.getCity());
        theater.setNumberOfScreens(request.getNumberOfScreens());
        theater.setStatus(request.getStatus() != null ? request.getStatus() : "ACTIVE");
    }

    private TheaterResponse mapToResponse(Theater theater) {
        return new TheaterResponse(
                theater.getId(),
                theater.getName(),
                theater.getAddress(),
                theater.getCity(),
                theater.getNumberOfScreens(),
                theater.getStatus()
        );
    }
}
