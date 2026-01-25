package com.egne.moviesapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import com.fasterxml.jackson.annotation.JsonIgnore;    //vältida JSON infinite loop

import java.util.HashSet;
import java.util.Set;


@Entity                                                 
public class Genre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;                          //Primary key, id on immutaatne

    @NotBlank                                 // Ei tohi olla tühi, max pikkus, DB-s kohustuslik, ei tohi olla duplikaat
    @Size(max = 100)
    @Column(nullable = false, unique = true)
    private String name;

    @ManyToMany(mappedBy = "genres")         //Movie on seose omanik
    @JsonIgnore
    private Set<Movie> movies = new HashSet<>();

    public Genre() {                        //GETTERID
    }

    public Genre(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Set<Movie> getMovies(){
        return movies;
    }

    public void setName(String name) {      //SETTERID
        this.name = name;
    }

    @Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Genre)) return false;
    Genre genre = (Genre) o;
    return getId() != null && getId().equals(genre.getId());
    }
@Override
public int hashCode() {
    return getClass().hashCode();
}


    
}
