package com.egne.moviesapi.controller;

import com.egne.moviesapi.entity.Actor;
import com.egne.moviesapi.service.ActorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController                            //ütleb Springile, see klass võtab vastu HTTP päringu JSON
@RequestMapping("/api/actors")
public class ActorController {

    private final ActorService actorService;   //service layer, äriloogika, väärtus tuleb konstruktorist, seda ei saa muuta ja null ei ole lubatud

    public ActorController(ActorService actorService){    //konstruktor
        this.actorService = actorService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Actor create(@Valid @RequestBody Actor actor){
        return actorService.create(actor);
    }

    @GetMapping
    public List<Actor> getAll(){
        return actorService.getAll();
    }

}
