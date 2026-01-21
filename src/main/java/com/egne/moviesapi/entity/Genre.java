package com.egne.moviesapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import com.fasterxml.jackson.annotation.JsonIgnore;    //vältida JSON infinite loop

import java.util.ArrayList;
import java.util.List;

@Entity                                                 
public class Genre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;                          //Primary key, id on immutaatne

    @NotBlank                                 // Ei tohi olla tühi, max pikkus, DB-s kohustuslik, ei tohi olla duplikaat
    @Size(max = 100)
    @Column(nullable = false, unique = true)
    private String name;

    public Genre() {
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

    public void setName(String name) {
        this.name = name;
    }

    @ManyToMany(mappedBy = "genres")        //Movie on seose omanik
    @JsonIgnore
    private List<Movie> movies = new ArrayList<>();
}
