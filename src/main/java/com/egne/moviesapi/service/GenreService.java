package com.egne.moviesapi.service;

import com.egne.moviesapi.entity.Genre;
import com.egne.moviesapi.repository.GenreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GenreService {

    private final GenreRepository genreRepository;

    public GenreService(GenreRepository genreRepository){
        this.genreRepository = genreRepository;
    }
    
    public List<Genre> getAllGenres(){         // GET/api/genres
        return genreRepository.findAll();      // Tagastab kõik zanrid, kasutab JpaRepository valmis meetodit
    }

    public Genre creatGenre(Genre genre){      // POST/api/genres   
        return genreRepository.save(genre);    //Salvestab uue zanri (töötab ka update puhul)
    }
}
