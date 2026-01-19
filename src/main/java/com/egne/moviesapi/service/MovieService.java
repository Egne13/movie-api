package com.egne.moviesapi.service;

import com.egne.moviesapi.entity.Movie;
import com.egne.moviesapi.repository.MovieRepository;
import org.springframework.stereotype.Service;
import com.egne.moviesapi.exception.ResourceNotFoundException;

import java.util.List;

@Service                          // ütleb Springile, see on äriloogika klass
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository){
        this.movieRepository = movieRepository;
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
    
}
