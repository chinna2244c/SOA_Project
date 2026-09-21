package com.klu.movieservice.config;

import com.klu.movieservice.entity.Movie;
import com.klu.movieservice.repository.MovieRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private final MovieRepository movieRepository;

    public DataInitializer(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Override
    public void run(String... args) {
        if (movieRepository.count() == 0) {
            Movie movie1 = new Movie();
            movie1.setTitle("Avatar: The Way of Water");
            movie1.setDescription("Jake Sully lives with his newfound family formed on the extrasolar moon Pandora.");
            movie1.setGenre("Sci-Fi/Action");
            movie1.setLanguage("English");
            movie1.setDuration(192);
            movie1.setReleaseDate(LocalDate.of(2022, 12, 16));
            movie1.setRating(7.6);
            movie1.setPosterUrl("https://example.com/avatar.jpg");
            movie1.setStatus("NOW_SHOWING");
            movieRepository.save(movie1);

            Movie movie2 = new Movie();
            movie2.setTitle("Oppenheimer");
            movie2.setDescription("The story of American scientist J. Robert Oppenheimer and his role in the development of the atomic bomb.");
            movie2.setGenre("Biography/Drama");
            movie2.setLanguage("English");
            movie2.setDuration(180);
            movie2.setReleaseDate(LocalDate.of(2023, 7, 21));
            movie2.setRating(8.9);
            movie2.setPosterUrl("https://example.com/oppenheimer.jpg");
            movie2.setStatus("NOW_SHOWING");
            movieRepository.save(movie2);

            Movie movie3 = new Movie();
            movie3.setTitle("Inception");
            movie3.setDescription("A thief who steals corporate secrets through dream-sharing technology.");
            movie3.setGenre("Sci-Fi/Action");
            movie3.setLanguage("English");
            movie3.setDuration(148);
            movie3.setReleaseDate(LocalDate.of(2010, 7, 16));
            movie3.setRating(8.8);
            movie3.setPosterUrl("https://example.com/inception.jpg");
            movie3.setStatus("NOW_SHOWING");
            movieRepository.save(movie3);
        }
    }
}
