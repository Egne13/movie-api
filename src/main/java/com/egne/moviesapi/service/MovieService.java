package com.egne.moviesapi.service;

import com.egne.moviesapi.entity.Movie;
import com.egne.moviesapi.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service                          // ütleb Springile, see on äriloogika klass
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository){
        this.movieRepository = movieRepository;
    }

    public List<Movie> getAllMovies(){       // küsib andmebaasist kõik filmid
        return movieRepository.findAll();
    }

    public Movie creatMovie(Movie movie){    // salvestab filmi ja tagastab salvestatud objekti koos id-ga
        return movieRepository.save(movie);
    }
    
}
