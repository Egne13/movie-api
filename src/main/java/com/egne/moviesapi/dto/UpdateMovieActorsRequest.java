package com.egne.moviesapi.dto;

import java.util.Set;

public class UpdateMovieActorsRequest{

    private Set<Long> actorIds;

    public Set<Long> getActorIds(){
        return actorIds;
    }

    public void setActorIds(Set<Long> actorIds){
        this.actorIds = actorIds;
    }
}
    
