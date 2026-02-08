package com.egne.moviesapi.controller;

import com.egne.moviesapi.entity.Actor;
import com.egne.moviesapi.entity.Movie;
import com.egne.moviesapi.service.ActorService;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Set;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController                            //ütleb Springile, see klass võtab vastu HTTP päringu JSON
@RequestMapping("/api/actors")
public class ActorController {

    private final ActorService actorService;   //service layer, äriloogika, väärtus tuleb konstruktorist, seda ei saa muuta ja null ei ole lubatud

    public ActorController(ActorService actorService){    //konstruktor
        this.actorService = actorService;
    }

    @PostMapping                               //POST- loo uus näitleja
    @ResponseStatus(HttpStatus.CREATED)
    public Actor createActor(@RequestBody Actor actor){
        return actorService.createActor(actor);
    }

    @GetMapping                                //GET kõik näitlejad, plaginatsioon ja nime järgi otsimine
    public Page<Actor> getActors(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(required = false) String name
    ){
        if (name != null){
            return actorService.searchActorsByName(name, page, size);
        }
        return actorService.getAllActors(page,size);
    }
    public String getMethodName(@RequestParam String param) {
        return new String();
    }
    

    @GetMapping("/{id}")                       //GET- üks näitleja ID järgi
    public Actor getActorById(@PathVariable Long id){
        return actorService.getActorById(id);
    }

    @GetMapping("/{id}/movies")                 //võta URL-st id ja küsi service-lt selle näitleja filmid
    public Set<Movie> getMoviesByActor(@PathVariable Long id){
        return actorService.getMoviesByActor(id);
    }

    @PatchMapping("/{id}")                    //Patch- osaline uuendus
    public Actor updateActor(@PathVariable Long id, @RequestBody Actor actor){
        return actorService.updateActor(id, actor);
    }

    @DeleteMapping("/{id}")                   //DELETE
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteActor(
        @PathVariable Long id,
        @RequestParam(defaultValue = "false") boolean force
    ){   
    actorService.deleteActor(id, force);
    }

    @PostMapping("/{actorId}/movies/{movieId}")  //ADD Actor <-> Movie seos
    public Actor addMovieToActor(
        @PathVariable Long actorId,
        @PathVariable Long movieId
    ){
        return actorService.addMovieToActor(actorId, movieId);
    }     

}
