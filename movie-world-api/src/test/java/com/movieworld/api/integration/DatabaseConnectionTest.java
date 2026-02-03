package com.movieworld.api.integration;

import com.movieworld.api.model.Movie;
import com.movieworld.api.repository.MovieRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
@DisplayName("Database Connection and CRUD Operations")
class DatabaseConnectionTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private MovieRepository movieRepository;

    @Test
    @DisplayName("should connect to database and create table")
    void shouldConnectToDatabase() {
        // This test verifies the database connection works
        // If this passes, the connection is successful
        assertThat(movieRepository).isNotNull();
    }

    @Test
    @DisplayName("should create a movie (CREATE)")
    void shouldCreateMovie() {
        Movie movie = new Movie("The Matrix", 1999, 8.7);
        movie = movieRepository.save(movie);

        assertThat(movie.getId()).isNotNull();
        assertThat(movie.getTitle()).isEqualTo("The Matrix");
    }

    @Test
    @DisplayName("should read a movie (READ)")
    void shouldReadMovie() {
        Movie movie = new Movie("Inception", 2010, 8.8);
        entityManager.persistAndFlush(movie);

        Optional<Movie> found = movieRepository.findById(movie.getId());

        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("Inception");
    }

    @Test
    @DisplayName("should read all movies")
    void shouldReadAllMovies() {
        entityManager.persistAndFlush(new Movie("Movie 1", 2020, 7.5));
        entityManager.persistAndFlush(new Movie("Movie 2", 2021, 8.0));

        List<Movie> movies = movieRepository.findAll();

        assertThat(movies).hasSizeGreaterThanOrEqualTo(2);
    }

    @Test
    @DisplayName("should update a movie (UPDATE)")
    void shouldUpdateMovie() {
        Movie movie = new Movie("Original Title", 2020, 7.0);
        entityManager.persistAndFlush(movie);

        movie.setTitle("Updated Title");
        movie.setRating(9.0);
        movieRepository.save(movie);
        entityManager.flush();
        entityManager.clear();

        Movie updated = entityManager.find(Movie.class, movie.getId());
        assertThat(updated.getTitle()).isEqualTo("Updated Title");
        assertThat(updated.getRating()).isEqualTo(9.0);
    }

    @Test
    @DisplayName("should delete a movie (DELETE)")
    void shouldDeleteMovie() {
        Movie movie = new Movie("To Delete", 2020, 5.0);
        entityManager.persistAndFlush(movie);
        Long id = movie.getId();

        movieRepository.deleteById(id);
        entityManager.flush();

        Optional<Movie> deleted = movieRepository.findById(id);
        assertThat(deleted).isEmpty();
    }
}
