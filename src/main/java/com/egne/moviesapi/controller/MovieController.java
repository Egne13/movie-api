package com.egne.moviesapi.controller;

import com.egne.moviesapi.entity.Movie;
import com.egne.moviesapi.service.MovieService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService){
        this.movieService = movieService;
    }

    @GetMapping                                           //GET- kõik filmid (200 ok)
    public List<Movie> getAllMovies(){
        return movieService.getAllMovies();
    }

    @PostMapping                                          //POST- filmi lisamine (201 ok)
    @ResponseStatus(HttpStatus.CREATED)
    public Movie createMovie(@RequestBody Movie movie){   //RequestBody ütleb Springile- Võta JSON body ja tee sellest Movie objekt
        return movieService.createMovie(movie);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)                //olemas film kustutakse ja vastus 204
    public void deleteMovie(@PathVariable Long id){
        movieService.deleteMovie(id);
    }

    @PatchMapping("/{id}")                         //PATCH päring sellele URL-ile
    public Movie updateMovie(
        @PathVariable Long id,                   //võtab id URL-ist
        @RequestBody Movie updatedMovie
    ){
        return movieService.updateMovie(id, updatedMovie);
    }
    
}
