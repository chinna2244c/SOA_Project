package com.klu.theaterservice.service;

import com.klu.theaterservice.dto.ShowRequest;
import com.klu.theaterservice.dto.ShowResponse;
import com.klu.theaterservice.entity.Show;
import com.klu.theaterservice.exception.InsufficientSeatsException;
import com.klu.theaterservice.exception.ResourceNotFoundException;
import com.klu.theaterservice.repository.ShowRepository;
import com.klu.theaterservice.repository.TheaterRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ShowServiceImpl implements ShowService {

    private final ShowRepository showRepository;
    private final TheaterRepository theaterRepository;

    public ShowServiceImpl(ShowRepository showRepository, TheaterRepository theaterRepository) {
        this.showRepository = showRepository;
        this.theaterRepository = theaterRepository;
    }

    @Override
    public List<ShowResponse> getAllShows() {
        return showRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ShowResponse getShowById(Long id) {
        Show show = showRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Show not found with id: " + id));
        return mapToResponse(show);
    }

    @Override
    public List<ShowResponse> getShowsByMovieId(Long movieId) {
        return showRepository.findByMovieId(movieId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ShowResponse> getShowsByTheaterId(Long theaterId) {
        return showRepository.findByTheaterId(theaterId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ShowResponse addShow(ShowRequest request) {
        if (!theaterRepository.existsById(request.getTheaterId())) {
            throw new ResourceNotFoundException("Theater not found with id: " + request.getTheaterId());
        }

        Show show = new Show();
        mapRequestToEntity(request, show);
        Show saved = showRepository.save(show);
        return mapToResponse(saved);
    }

    @Override
    @Transactional
    public ShowResponse updateShow(Long id, ShowRequest request) {
        Show show = showRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Show not found with id: " + id));

        if (!theaterRepository.existsById(request.getTheaterId())) {
            throw new ResourceNotFoundException("Theater not found with id: " + request.getTheaterId());
        }

        mapRequestToEntity(request, show);
        Show updated = showRepository.save(show);
        return mapToResponse(updated);
    }

    @Override
    @Transactional
    public void deleteShow(Long id) {
        Show show = showRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Show not found with id: " + id));
        showRepository.delete(show);
    }

    @Override
    @Transactional
    public ShowResponse updateAvailableSeats(Long id, Integer seatCountChange) {
        Show show = showRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Show not found with id: " + id));

        int newAvailableSeats = show.getAvailableSeats() - seatCountChange; // seatCountChange > 0 means seats booked, < 0 means seats restored
        if (newAvailableSeats < 0) {
            throw new InsufficientSeatsException("Not enough seats available. Requested: " + seatCountChange + ", Available: " + show.getAvailableSeats());
        }

        show.setAvailableSeats(newAvailableSeats);
        Show updated = showRepository.save(show);
        return mapToResponse(updated);
    }

    private void mapRequestToEntity(ShowRequest request, Show show) {
        show.setMovieId(request.getMovieId());
        show.setTheaterId(request.getTheaterId());
        show.setScreenNumber(request.getScreenNumber());
        show.setShowDate(request.getShowDate());
        show.setShowTime(request.getShowTime());
        show.setTicketPrice(request.getTicketPrice());
        show.setAvailableSeats(request.getAvailableSeats());
    }

    private ShowResponse mapToResponse(Show show) {
        return new ShowResponse(
                show.getId(),
                show.getMovieId(),
                show.getTheaterId(),
                show.getScreenNumber(),
                show.getShowDate(),
                show.getShowTime(),
                show.getTicketPrice(),
                show.getAvailableSeats()
        );
    }
}
