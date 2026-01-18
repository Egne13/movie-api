package com.egne.moviesapi.service;

import com.egne.moviesapi.entity.Actor;
import com.egne.moviesapi.repository.ActorRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service                            // et controller ei räägiks otse andmebaasiga, sellepärast service
public class ActorService {

    private final ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository){
        this.actorRepository = actorRepository;
    }

    public Actor create(Actor actor){
        return actorRepository.save(actor);
    }

    public List<Actor> getAll(){
        return actorRepository.findAll();
    }
    
}
