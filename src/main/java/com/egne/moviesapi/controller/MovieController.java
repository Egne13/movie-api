package com.egne.moviesapi.controller;

import com.egne.moviesapi.entity.Movie;
import com.egne.moviesapi.service.MovieService;
import com.egne.moviesapi.dto.UpdateMovieActorsRequest;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.data.domain.Page;               //Pagination´ile
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService){
        this.movieService = movieService;
    }

    @GetMapping                                          //GET, kõik filimid, pagination                           
    public Page<Movie> getAllMovies(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
    ){
        return movieService.getAllMovies(page, size);
    }

    @PostMapping                                          //POST- filmi lisamine (201 ok)
    @ResponseStatus(HttpStatus.CREATED)
    public Movie createMovie(@RequestBody Movie movie){   //RequestBody ütleb Springile- Võta JSON body ja tee sellest Movie objekt
        return movieService.createMovie(movie);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)                //olemas film kustutakse 
    public void deleteMovie(
        @PathVariable Long id,
        @RequestParam(defaultValue = "false") boolean force
    ){ 
        movieService.deleteMovie(id, force);
    }

    @PatchMapping("/{id}")                         //PATCH päring sellele URL-ile
    public Movie updateMovie(
        @PathVariable Long id,                   //võtab id URL-ist
        @RequestBody Movie updatedMovie
    ){
        return movieService.updateMovie(id, updatedMovie);
    }

    @PostMapping("/{movieId}/genres/{genreId}")   //URL-s on kaks väärtust
    public Movie addGenreToMovie(
        @PathVariable Long movieId,               //Spring võtab 1 väärtuse URL-st ja paneb siia
        @PathVariable Long genreId                // Spring võtab 2 väärtuse URL-st ja paneb siia
    ){
        return movieService.addGenreToMovie(movieId, genreId);
    }

    @GetMapping("/search")                       //API endpoint
    public Page<Movie> searchMovies(
        @RequestParam String title,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
    ){
        return movieService.searchMoviesByTitle(title, page, size);
    }

    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable Long id){
        return movieService.getMovieById(id);
    }

    @PatchMapping("/{id}")
    public Movie updateMovieActors(
        @PathVariable Long id,
        @RequestBody UpdateMovieActorsRequest request
    ){
        return movieService.updateMovieActors(id, request);
    }

    
}
