package com.egne.moviesapi.service;

import com.egne.moviesapi.entity.Actor;
import com.egne.moviesapi.entity.Movie;
import com.egne.moviesapi.exception.ResourceNotFoundException;
import com.egne.moviesapi.repository.ActorRepository;
import com.egne.moviesapi.repository.MovieRepository;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.Set;


@Service                            // et controller ei räägiks otse andmebaasiga, sellepärast service
public class ActorService {

    private final ActorRepository actorRepository;
    private final MovieRepository movieRepository;

                  //konstruktor dependensy injection
    public ActorService(ActorRepository actorRepository, MovieRepository movieRepository){
        this.actorRepository = actorRepository;
        this.movieRepository = movieRepository;
    }

                  //CREAT- lisa uus näitleja
    public Actor createActor(Actor actor){
        return actorRepository.save(actor);
    }


                  //READ- üks näitleja ID järgi
    public Actor getActorById(Long id){
        return actorRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Actor not found with id " +id));
    }  
    
                  //PATCH- osaline uuendus
    public Actor updateActor(Long id, Actor updatedActor){
        Actor existingActor = getActorById(id);

        if (updatedActor.getName() != null){
            existingActor.setName(updatedActor.getName());
        }

        if(updatedActor.getBirthDate() != null){
            existingActor.setBirthDate(updatedActor.getBirthDate());
        }

        return actorRepository.save(existingActor);
    }  
    
                   //DELETE
    public void deleteActor(Long id, boolean force){
        Actor actor = actorRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException(
            "Actor not found with id " +id
        ));

        if (!force && !actor.getMovies().isEmpty()){
            throw new IllegalStateException(
                "Cannot delete actor '" + actor.getName() +
                "' because they are associated with " +
            actor.getMovies().size() + " movies"
            );
        }

        if (force){
            for (Movie movie : actor.getMovies()){
                movie.getActors().remove(actor);
            }
            actor.getMovies().clear();
        }
        
        actorRepository.delete(actor);
    }

                   // ADD Actor <-> Movie seos
    public Actor addMovieToActor(Long actorId, Long movieId){
        Actor actor = getActorById(actorId);
        Movie movie = movieRepository.findById(movieId)
        .orElseThrow(() -> new RuntimeException("Movie not found with id " + movieId));

        actor.getMovies().add(movie);    //see lisab seose
        return actorRepository.save(actor);

    }   
    
    public Set<Movie> getMoviesByActor(Long id){
        Actor actor = actorRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Actor not found with id " + id));

        return actor.getMovies();
    }

    public Page<Actor> searchActorsByName(String name, int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return actorRepository.findByNameContainingIgnoreCase(name, pageable);
    }

    public Page<Actor> getAllActors(int page, int size){    //READ, kõik näitlejad, plaginatsioon
        Pageable pageable = PageRequest.of(page, size);
        return actorRepository.findAll(pageable);

    }
}
