package com.klu.theaterservice.config;

import com.klu.theaterservice.entity.Show;
import com.klu.theaterservice.entity.Theater;
import com.klu.theaterservice.repository.ShowRepository;
import com.klu.theaterservice.repository.TheaterRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final TheaterRepository theaterRepository;
    private final ShowRepository showRepository;

    public DataInitializer(TheaterRepository theaterRepository, ShowRepository showRepository) {
        this.theaterRepository = theaterRepository;
        this.showRepository = showRepository;
    }

    @Override
    public void run(String... args) {
        if (theaterRepository.count() == 0) {
            Theater theater1 = new Theater();
            theater1.setName("PVR Cinemas - Forum Mall");
            theater1.setAddress("Koramangala, Hosur Road");
            theater1.setCity("Bengaluru");
            theater1.setNumberOfScreens(8);
            theater1.setStatus("ACTIVE");
            Theater savedTheater1 = theaterRepository.save(theater1);

            Theater theater2 = new Theater();
            theater2.setName("INOX - Mantri Square");
            theater2.setAddress("Malleshwaram, Sampige Road");
            theater2.setCity("Bengaluru");
            theater2.setNumberOfScreens(6);
            theater2.setStatus("ACTIVE");
            Theater savedTheater2 = theaterRepository.save(theater2);

            // Seed sample shows
            Show show1 = new Show();
            show1.setMovieId(1L);
            show1.setTheaterId(savedTheater1.getId());
            show1.setScreenNumber(1);
            show1.setShowDate(LocalDate.now().plusDays(1));
            show1.setShowTime(LocalTime.of(14, 30));
            show1.setTicketPrice(250.0);
            show1.setAvailableSeats(100);
            showRepository.save(show1);

            Show show2 = new Show();
            show2.setMovieId(2L);
            show2.setTheaterId(savedTheater1.getId());
            show2.setScreenNumber(2);
            show2.setShowDate(LocalDate.now().plusDays(1));
            show2.setShowTime(LocalTime.of(18, 0));
            show2.setTicketPrice(300.0);
            show2.setAvailableSeats(120);
            showRepository.save(show2);

            Show show3 = new Show();
            show3.setMovieId(1L);
            show3.setTheaterId(savedTheater2.getId());
            show3.setScreenNumber(1);
            show3.setShowDate(LocalDate.now().plusDays(1));
            show3.setShowTime(LocalTime.of(19, 30));
            show3.setTicketPrice(220.0);
            show3.setAvailableSeats(80);
            showRepository.save(show3);
        }
    }
}
