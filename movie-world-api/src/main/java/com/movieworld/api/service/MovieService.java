package com.movieworld.api.service;

import com.movieworld.api.model.Movie;
import com.movieworld.api.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public List<Movie> findAll() {
        return movieRepository.findAll();
    }

    public Optional<Movie> findById(Long id) {
        return movieRepository.findById(id);
    }

    public Movie create(Movie movie) {
        movie.setId(null);
        return movieRepository.save(movie);
    }

    public Optional<Movie> update(Long id, Movie movie) {
        return movieRepository.findById(id)
                .map(existing -> {
                    existing.setTitle(movie.getTitle());
                    existing.setReleaseYear(movie.getReleaseYear());
                    existing.setRating(movie.getRating());
                    return movieRepository.save(existing);
                });
    }

    public boolean deleteById(Long id) {
        if (movieRepository.existsById(id)) {
            movieRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
