package com.movieworld.api.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.movieworld.api.model.Movie;
import com.movieworld.api.service.MovieService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(MovieController.class)
@DisplayName("MovieController")
class MovieControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private MovieService movieService;

    private Movie sampleMovie;

    @BeforeEach
    void setUp() {
        sampleMovie = new Movie("Inception", 2010, 8.8);
        sampleMovie.setId(1L);
    }

    @Nested
    @DisplayName("GET /api/movies")
    class GetAllMovies {

        @Test
        @DisplayName("returns 200 and list of movies")
        void returnsAllMovies() throws Exception {
            when(movieService.findAll()).thenReturn(List.of(sampleMovie));

            mockMvc.perform(get("/api/movies"))
                    .andExpect(status().isOk())
                    .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$", hasSize(1)))
                    .andExpect(jsonPath("$[0].id", is(1)))
                    .andExpect(jsonPath("$[0].title", is("Inception")))
                    .andExpect(jsonPath("$[0].releaseYear", is(2010)))
                    .andExpect(jsonPath("$[0].rating", is(8.8)));

            verify(movieService).findAll();
        }

        @Test
        @DisplayName("returns 200 and empty array when no movies")
        void returnsEmptyList() throws Exception {
            when(movieService.findAll()).thenReturn(List.of());

            mockMvc.perform(get("/api/movies"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$", hasSize(0)));

            verify(movieService).findAll();
        }
    }

    @Nested
    @DisplayName("GET /api/movies/{id}")
    class GetMovieById {

        @Test
        @DisplayName("returns 200 and movie when id exists")
        void returnsMovieWhenExists() throws Exception {
            when(movieService.findById(1L)).thenReturn(java.util.Optional.of(sampleMovie));

            mockMvc.perform(get("/api/movies/1"))
                    .andExpect(status().isOk())
                    .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.id", is(1)))
                    .andExpect(jsonPath("$.title", is("Inception")))
                    .andExpect(jsonPath("$.releaseYear", is(2010)))
                    .andExpect(jsonPath("$.rating", is(8.8)));

            verify(movieService).findById(1L);
        }

        @Test
        @DisplayName("returns 404 when id does not exist")
        void returns404WhenNotExists() throws Exception {
            when(movieService.findById(999L)).thenReturn(java.util.Optional.empty());

            mockMvc.perform(get("/api/movies/999"))
                    .andExpect(status().isNotFound());

            verify(movieService).findById(999L);
        }
    }

    @Nested
    @DisplayName("POST /api/movies")
    class CreateMovie {

        @Test
        @DisplayName("returns 201 and created movie")
        void createsMovie() throws Exception {
            Movie toCreate = new Movie("The Matrix", 1999, 8.7);
            Movie created = new Movie("The Matrix", 1999, 8.7);
            created.setId(2L);
            when(movieService.create(any(Movie.class))).thenReturn(created);

            mockMvc.perform(post("/api/movies")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(toCreate)))
                    .andExpect(status().isCreated())
                    .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.id", is(2)))
                    .andExpect(jsonPath("$.title", is("The Matrix")))
                    .andExpect(jsonPath("$.releaseYear", is(1999)))
                    .andExpect(jsonPath("$.rating", is(8.7)));

            verify(movieService).create(any(Movie.class));
        }
    }

    @Nested
    @DisplayName("PUT /api/movies/{id}")
    class UpdateMovie {

        @Test
        @DisplayName("returns 200 and updated movie when id exists")
        void updatesMovieWhenExists() throws Exception {
            Movie toUpdate = new Movie("Inception Updated", 2010, 9.0);
            Movie updated = new Movie("Inception Updated", 2010, 9.0);
            updated.setId(1L);
            when(movieService.update(eq(1L), any(Movie.class))).thenReturn(java.util.Optional.of(updated));

            mockMvc.perform(put("/api/movies/1")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(toUpdate)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id", is(1)))
                    .andExpect(jsonPath("$.title", is("Inception Updated")))
                    .andExpect(jsonPath("$.rating", is(9.0)));

            verify(movieService).update(eq(1L), any(Movie.class));
        }

        @Test
        @DisplayName("returns 404 when id does not exist")
        void returns404WhenNotExists() throws Exception {
            Movie toUpdate = new Movie("Inception", 2010, 9.0);
            when(movieService.update(eq(999L), any(Movie.class))).thenReturn(java.util.Optional.empty());

            mockMvc.perform(put("/api/movies/999")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(toUpdate)))
                    .andExpect(status().isNotFound());

            verify(movieService).update(eq(999L), any(Movie.class));
        }
    }

    @Nested
    @DisplayName("DELETE /api/movies/{id}")
    class DeleteMovie {

        @Test
        @DisplayName("returns 204 when movie is deleted")
        void deletesMovieWhenExists() throws Exception {
            when(movieService.deleteById(1L)).thenReturn(true);

            mockMvc.perform(delete("/api/movies/1"))
                    .andExpect(status().isNoContent());

            verify(movieService).deleteById(1L);
        }

        @Test
        @DisplayName("returns 404 when id does not exist")
        void returns404WhenNotExists() throws Exception {
            when(movieService.deleteById(999L)).thenReturn(false);

            mockMvc.perform(delete("/api/movies/999"))
                    .andExpect(status().isNotFound());

            verify(movieService).deleteById(999L);
        }
    }
}
