package com.egne.moviesapi.dto;

import java.util.Set;

public class CreateMovieRequest {      //loo uus film koos näitleja ja zanriga

    private String title;
    private Integer releaseYear;
    private Integer duration;
    
    private Set<Long> genreIds;       //zanri ID

    private Set<Long> actorIds;       //näileja ID

    public String getTitle(){
        return title;
    }

    public Integer getReleaseYear(){
        return releaseYear;
    }

    public Integer getDuration(){
        return duration;
    }

    public Set<Long> getGenreIds(){
        return genreIds;
    }

    public Set<Long> getActorIds(){
        return actorIds;
    }
}
