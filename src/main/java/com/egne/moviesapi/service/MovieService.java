package com.egne.moviesapi.service;

import com.egne.moviesapi.entity.Movie;
import com.egne.moviesapi.entity.Actor;
import com.egne.moviesapi.entity.Genre;
import com.egne.moviesapi.repository.MovieRepository;
import com.egne.moviesapi.repository.GenreRepository;
import org.springframework.stereotype.Service;
import com.egne.moviesapi.exception.ResourceNotFoundException;

import org.springframework.data.domain.Page;      //Pagination impordid
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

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

    public Movie getMovieById(Long id){
        return movieRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Movie not found with id " + id));
    }
    
// Kui need on olemas, töötab ka controller
    public List<Movie> getAllMovies(){       // küsib andmebaasist kõik filmid
        return movieRepository.findAll();
    }

    public Movie createMovie(Movie movie){    // salvestab filmi ja tagastab salvestatud objekti koos id-ga
        return movieRepository.save(movie);
    }

    public void deleteMovie(Long id, boolean force){         // kustutamine
        Movie movie = movieRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException(
            "Movie not found with id " + id
        ));

        if (!force && (!movie.getGenres().isEmpty() || !movie.getActors().isEmpty())){
            throw new IllegalStateException(
               "Cannot delete movie '" + movie.getTitle() +
               "' because it has associated genres or actors"  
            );
        }

        if (force){

            for (Genre genre : movie.getGenres()){
                genre.getMovies().remove(movie);
            }
            movie.getGenres().clear();

            for (Actor actor : movie.getActors()){
                actor.getMovies().remove(movie);
            }
            movie.getActors().clear();
        }

        movieRepository.delete(movie);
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

    public Page<Movie> getAllMovies(int page, int size){     //Page (andmed+info), page (mitmes leht, algab 0-st), size (mitu elementi lehel)
        Pageable pageable = PageRequest.of(page, size);
        return movieRepository.findAll(pageable);
    }

    public Page<Movie> searchMoviesByTitle(String title, int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return movieRepository.findByTitleContainingIgnoreCase(title, pageable);
    }
    
}
