package com.egne.moviesapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.HashSet;


@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String title;

    @Min(1888)
    @Column(nullable = false)
    private Integer releaseYear;

    @Min(1)
    @Column(nullable = false)
    private Integer duration;

    public Long getId(){           //getterid ja setterid
        return id;
    }
    
    public String getTitle(){
        return title;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public Integer getReleaseYear(){
        return releaseYear;
    }

    public void setReleaseYear(Integer releaseYear){
        this.releaseYear = releaseYear;
    }

    public Integer getDuration(){
        return duration;
    }

    public void setDuration(Integer duration){
        this.duration = duration;
    }

    public void setActors(Set<Actor> actors){
        this.actors = actors;
    }

    public void addActor(Actor actor){     //actor ja genres seostamine moviega.
        this.actors.add(actor);
        actor.getMovies().add(this);
    }

    public void addGenre(Genre genre){
        this.genres.add(genre);
        genre.getMovies().add(this);
    }

    @ManyToMany                          //palju filme <-> palju zanre
    @JoinTable(                          //luuakse vahetabel (movie_genres), JoinTable on ainult ühel pool 
        name = "movie_genres",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    private Set<Genre> genres = new HashSet<>();    //muidu tuleb NullPointerException

    public Set<Genre> getGenres(){
        return genres;
    }

    public void setGenres(Set<Genre> genres){
        this.genres = genres;
    }

    @ManyToMany
    @JoinTable(
        name = "movie_actors",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "actor_id")
    )
    @JsonIgnore
    private Set<Actor> actors = new HashSet<>();

    public Set<Actor> getActors(){
        return actors;
    }

    @Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Movie)) return false;
    Movie movie = (Movie) o;
    return getId() != null && getId().equals(movie.getId());
}

    @Override
public int hashCode() {
    return getClass().hashCode();
}


}
