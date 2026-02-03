package com.movieworld.api.service;

import com.movieworld.api.model.Movie;
import com.movieworld.api.repository.MovieRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("MovieService")
class MovieServiceTest {

    @Mock
    private MovieRepository movieRepository;

    @InjectMocks
    private MovieService movieService;

    private Movie sampleMovie;

    @BeforeEach
    void setUp() {
        sampleMovie = new Movie("Inception", 2010, 8.8);
        sampleMovie.setId(1L);
    }

    @Nested
    @DisplayName("findAll")
    class FindAll {

        @Test
        @DisplayName("returns all movies from repository")
        void returnsAllMovies() {
            Movie another = new Movie("The Matrix", 1999, 8.7);
            another.setId(2L);
            List<Movie> movies = Arrays.asList(sampleMovie, another);
            when(movieRepository.findAll()).thenReturn(movies);

            List<Movie> result = movieService.findAll();

            assertThat(result).hasSize(2).containsExactly(sampleMovie, another);
            verify(movieRepository).findAll();
        }

        @Test
        @DisplayName("returns empty list when no movies exist")
        void returnsEmptyListWhenNoMovies() {
            when(movieRepository.findAll()).thenReturn(List.of());

            List<Movie> result = movieService.findAll();

            assertThat(result).isEmpty();
            verify(movieRepository).findAll();
        }
    }

    @Nested
    @DisplayName("findById")
    class FindById {

        @Test
        @DisplayName("returns movie when id exists")
        void returnsMovieWhenExists() {
            when(movieRepository.findById(1L)).thenReturn(Optional.of(sampleMovie));

            Optional<Movie> result = movieService.findById(1L);

            assertThat(result).isPresent().contains(sampleMovie);
            verify(movieRepository).findById(1L);
        }

        @Test
        @DisplayName("returns empty when id does not exist")
        void returnsEmptyWhenNotExists() {
            when(movieRepository.findById(999L)).thenReturn(Optional.empty());

            Optional<Movie> result = movieService.findById(999L);

            assertThat(result).isEmpty();
            verify(movieRepository).findById(999L);
        }
    }

    @Nested
    @DisplayName("create")
    class Create {

        @Test
        @DisplayName("sets id to null and saves movie")
        void setsIdNullAndSaves() {
            Movie input = new Movie("Inception", 2010, 8.8);
            input.setId(99L);
            when(movieRepository.save(any(Movie.class))).thenAnswer(inv -> {
                Movie m = inv.getArgument(0);
                Movie saved = new Movie(m.getTitle(), m.getReleaseYear(), m.getRating());
                saved.setId(1L);
                return saved;
            });

            Movie result = movieService.create(input);

            ArgumentCaptor<Movie> captor = ArgumentCaptor.forClass(Movie.class);
            verify(movieRepository).save(captor.capture());
            assertThat(captor.getValue().getId()).isNull();
            assertThat(captor.getValue().getTitle()).isEqualTo("Inception");
            assertThat(captor.getValue().getReleaseYear()).isEqualTo(2010);
            assertThat(captor.getValue().getRating()).isEqualTo(8.8);
            assertThat(result.getId()).isEqualTo(1L);
        }
    }

    @Nested
    @DisplayName("update")
    class Update {

        @Test
        @DisplayName("updates and returns movie when id exists")
        void updatesWhenExists() {
            Movie updated = new Movie("Inception Updated", 2010, 9.0);
            when(movieRepository.findById(1L)).thenReturn(Optional.of(sampleMovie));
            when(movieRepository.save(any(Movie.class))).thenAnswer(inv -> inv.getArgument(0));

            Optional<Movie> result = movieService.update(1L, updated);

            assertThat(result).isPresent();
            assertThat(result.get().getTitle()).isEqualTo("Inception Updated");
            assertThat(result.get().getReleaseYear()).isEqualTo(2010);
            assertThat(result.get().getRating()).isEqualTo(9.0);
            verify(movieRepository).findById(1L);
            verify(movieRepository).save(sampleMovie);
        }

        @Test
        @DisplayName("returns empty when id does not exist")
        void returnsEmptyWhenNotExists() {
            Movie updated = new Movie("Inception", 2010, 9.0);
            when(movieRepository.findById(999L)).thenReturn(Optional.empty());

            Optional<Movie> result = movieService.update(999L, updated);

            assertThat(result).isEmpty();
            verify(movieRepository).findById(999L);
            verify(movieRepository, never()).save(any(Movie.class));
        }
    }

    @Nested
    @DisplayName("deleteById")
    class DeleteById {

        @Test
        @DisplayName("returns true and deletes when id exists")
        void deletesWhenExists() {
            when(movieRepository.existsById(1L)).thenReturn(true);

            boolean result = movieService.deleteById(1L);

            assertThat(result).isTrue();
            verify(movieRepository).existsById(1L);
            verify(movieRepository).deleteById(1L);
        }

        @Test
        @DisplayName("returns false and does not delete when id does not exist")
        void returnsFalseWhenNotExists() {
            when(movieRepository.existsById(999L)).thenReturn(false);

            boolean result = movieService.deleteById(999L);

            assertThat(result).isFalse();
            verify(movieRepository).existsById(999L);
            verify(movieRepository, never()).deleteById(any(Long.class));
        }
    }
}
