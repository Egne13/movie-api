package com.egne.moviesapi.service;

import com.egne.moviesapi.entity.Genre;
import com.egne.moviesapi.entity.Movie;
import com.egne.moviesapi.exception.ResourceNotFoundException;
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

    public void deleteGenre(Long id, boolean force){
        Genre genre = genreRepository.findById(id)
        .orElseThrow(() ->new ResourceNotFoundException(
            "Genre not found with id " + id));

            if (!force && !genre.getMovies().isEmpty()){
                throw new IllegalStateException(
                    "Cannot delete genre '" + genre.getName() +
            "' because it has " + genre.getMovies().size() +
            " associated movies"
                );
            }

                      // FORCE DELETE - eemaldame seosed
            if (force){
                for (Movie movie : genre.getMovies()){
                    movie.getGenres().remove(genre);
                }
                genre.getMovies().clear();
            }
            genreRepository.delete(genre);          
    }
}
