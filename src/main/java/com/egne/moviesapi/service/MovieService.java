package com.egne.moviesapi.service;

import com.egne.moviesapi.entity.Movie;
import com.egne.moviesapi.entity.Actor;
import com.egne.moviesapi.entity.Genre;
import com.egne.moviesapi.repository.MovieRepository;
import com.egne.moviesapi.repository.GenreRepository;
import com.egne.moviesapi.repository.ActorRepository;
import org.springframework.stereotype.Service;
import com.egne.moviesapi.exception.ResourceNotFoundException;
import com.egne.moviesapi.dto.CreateMovieRequest;
import com.egne.moviesapi.dto.UpdateMovieActorsRequest;

import org.springframework.data.domain.Page;      //Pagination impordid
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.HashSet;
import java.util.Set;

@Service                          // ütleb Springile, see on äriloogika klass
public class MovieService {

    private final MovieRepository movieRepository;
    private final GenreRepository genreRepository;
    private final ActorRepository actorRepository;

    public MovieService(
        MovieRepository movieRepository,
        GenreRepository genreRepository,
        ActorRepository actorRepository
    ){
        this.movieRepository = movieRepository;
        this.genreRepository = genreRepository;
        this.actorRepository = actorRepository;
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

    public Page<Movie> getMoviesByYear(Integer year, int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return movieRepository.findByReleaseYear(year, pageable);
    }

    public Page<Movie> searchMoviesByTitle(String title, int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return movieRepository.findByTitleContainingIgnoreCase(title, pageable);
    }

    public Movie updateMovieActors(Long movieId, UpdateMovieActorsRequest request){

        Movie movie = movieRepository.findById(movieId)               //leia film andmebaasist, kui ei ole 404
        .orElseThrow(() ->
        new ResourceNotFoundException("Movie not found with id " + movieId)
    );
    Set<Long> actorIds = request.getActorIds();                       //võta requesti näitlejate ID-d 

    if (actorIds == null){                                     //kui body on tühi või null - eemalda kõik näitlejad
        movie.getActors().clear();
        return movieRepository.save(movie);
    }

    Set<Actor> newActors = new HashSet<> (actorRepository.findAllById(actorIds));     //lae kõik actorid ID järgi

    if (newActors.size() != actorIds.size()){                                        //kui mõni ID ei eksisteeri on viga
        throw new ResourceNotFoundException("One or more actors not found");
    }
    movie.setActors(newActors);                   //asendame filmi näitlejate listi (lisab uued, eemaldab need mida enam pole)

    return movieRepository.save(movie);           //salvestab - tagastab uuendatud filmi
    
    }

    public Movie createMovieWithRelation(CreateMovieRequest request){

        Movie movie = new Movie();
        movie.setTitle(request.getTitle());
        movie.setReleaseYear(request.getReleaseYear());
        movie.setDuration(request.getDuration());

        if (request.getGenreIds() != null && !request.getGenreIds().isEmpty()){                   //zanrid
            Set<Genre> genres = new HashSet<>(genreRepository.findAllById(request.getGenreIds()));

            if (genres.size() != request.getGenreIds().size()){
                throw new ResourceNotFoundException("One or more genres not found");
            }

            movie.setGenres(genres);
        }

        if (request.getActorIds() != null && !request.getActorIds().isEmpty()){
            Set<Actor> actors = new HashSet<>(actorRepository.findAllById(request.getActorIds()));

            if (actors.size() != request.getActorIds().size()){
                throw new ResourceNotFoundException("One or more actors not found");
            }

            movie.setActors(actors);
        }

        return movieRepository.save(movie);

    }

    public Movie createMovieWithRelations(CreateMovieRequest request){            //Loo film koos näitleja ja zanriga

        Movie movie = new Movie();
        movie.setTitle(request.getTitle());
        movie.setReleaseYear(request.getReleaseYear());
        movie.setDuration(request.getDuration());

        if (request.getGenreIds() != null && !request.getGenreIds().isEmpty()){   //zanr
            Set<Genre> genres = new HashSet<>(
                genreRepository.findAllById(request.getGenreIds())
            );

            if (genres.size() != request.getGenreIds().size()){
                throw new ResourceNotFoundException("One or more genres not found");
            }

            movie.setGenres(genres);
        }

        if (request.getActorIds() != null && !request.getActorIds().isEmpty()){    //näitleja
            Set<Actor> actors = new HashSet<>(
                actorRepository.findAllById(request.getActorIds())
            ); 

            if (actors.size() != request.getActorIds().size()){
                throw new ResourceNotFoundException("One or more actors not found");
            }

            movie.setActors(actors);
        }

        return movieRepository.save(movie);
    }

    public List<Movie> getMoviesByYear(Integer year){
        return movieRepository.findByReleaseYear(year);
    }

    public Page<Movie> getMoviesByGenre(Long genreId, int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return movieRepository.findByGenres_Id(genreId, pageable);
    }

    public Set<Actor> getMovieActors(Long movieId){

        Movie movie = movieRepository.findById(movieId)
        .orElseThrow(() ->
        new ResourceNotFoundException("Movie not found with id " + movieId)
    );
    return movie.getActors();
    }

    
}
