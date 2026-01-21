package com.egne.moviesapi.service;

import com.egne.moviesapi.entity.Movie;
import com.egne.moviesapi.entity.Genre;
import com.egne.moviesapi.repository.MovieRepository;
import com.egne.moviesapi.repository.GenreRepository;
import org.springframework.stereotype.Service;
import com.egne.moviesapi.exception.ResourceNotFoundException;

import java.util.List;

@Service                          // ütleb Springile, see on äriloogika klass
public class MovieService {

    private final MovieRepository movieRepository;
    private final GenreRepository genreRepository;

    public MovieService(MovieRepository movieRepository,
        GenreRepository genreRepository){
        this.movieRepository = movieRepository;
        this.genreRepository = genreRepository;
    }
// Kui need on olemas, töötab ka controller
    public List<Movie> getAllMovies(){       // küsib andmebaasist kõik filmid
        return movieRepository.findAll();
    }

    public Movie createMovie(Movie movie){    // salvestab filmi ja tagastab salvestatud objekti koos id-ga
        return movieRepository.save(movie);
    }

    public void deleteMovie(Long id){         // kustutamine
        if (!movieRepository.existsById(id)){
            throw new ResourceNotFoundException("Movie not found with id " + id);
        }
        movieRepository.deleteById(id);
    }

    public Movie updateMovie(Long id, Movie updatedMovie){

        Movie existingMovie = movieRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException(
            "Movie not found with id " + id));

            if (updatedMovie.getTitle() != null){                     //muudame ainult seda, mis tuli-- if(...)!=null, mis ei tulnud jääb samaks
                existingMovie.setTitle(updatedMovie.getTitle());
            }

            if (updatedMovie.getReleaseYear() != null){
                existingMovie.setReleaseYear(updatedMovie.getReleaseYear());
            }

            if (updatedMovie.getDuration() != null){
                existingMovie.setDuration(updatedMovie.getDuration());
            }

            return movieRepository.save(existingMovie);
    }

    public Movie addGenreToMovie(Long movieId, Long genreId){
        Movie movie = movieRepository.findById(movieId)
        .orElseThrow(() -> new RuntimeException("Movie not found"));

        Genre genre = genreRepository.findById(genreId)
        .orElseThrow(() -> new RuntimeException("Genre not found"));

        movie.getGenres().add(genre);

        return movieRepository.save(movie);
    }
    
}
