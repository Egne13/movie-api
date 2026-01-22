package com.egne.moviesapi.controller;

import com.egne.moviesapi.entity.Genre;
import com.egne.moviesapi.service.GenreService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController                            //See klass tagastab JSON-i, mitte HTML-i
@RequestMapping("/api/genres")             //Kõik endpontid algavad- api/genres
public class GenreController {

    private final GenreService genreService;

    public GenreController(GenreService genreService){
        this.genreService = genreService;
    }
    
    @GetMapping
    public List<Genre> getAllGenres(){
        return genreService.getAllGenres();
    }

    @PostMapping
    public ResponseEntity<Genre> createGenre(@Valid @RequestBody Genre genre){  //Valid käivitab NotBlank, Size jne
        Genre createdGenre = genreService.creatGenre(genre);
        return new ResponseEntity<>(createdGenre, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGenre(
        @PathVariable Long id,
        @RequestParam(defaultValue = "false") boolean force
    ){
        genreService.deleteGenre(id, force);
    }
    
    }
    
    
    
    

