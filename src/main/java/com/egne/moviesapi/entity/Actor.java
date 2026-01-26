package com.egne.moviesapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity                               // JPA tabel
public class Actor {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)    //primaarvõti
 private Long id;
 
 @NotBlank                                          // nimi ei tohi olla tühi
 @Column(nullable = false)
 private String name;

 @Past                                           // sünnikuupäev peab olema minevikus   
 @Column(nullable = false)
 private LocalDate birthDate;                   // ISO-8601 kuupäev

 @ManyToMany(mappedBy = "actors")
 @JsonIgnore
 private Set<Movie> movies = new HashSet<>();


 public Actor(String name, LocalDate birDate){
   this.name = name;
   this.birthDate = birDate;
 }

 public Set<Movie> getMovies(){
   return movies;
 }


 public Actor(){
 }
                                                //getterid ja setterid
 public Long getId(){
    return id;
 }

 public String getName(){
    return name;
 }

 public LocalDate getBirthDate(){
    return birthDate;
 }

 public void setId(Long id){
    this.id = id;
 }

 public void setName(String name){
    this.name = name;
 }

 public void setBirthDate(LocalDate birthDate){
    this.birthDate = birthDate;
 }

 public void setMovies(Set<Movie> movies){
   this.movies = movies;
 }

  @Override
 public boolean equals(Object o){
   if (this == o) 
      return true;
   if (!(o instanceof Actor))
      return false;
   Actor actor = (Actor) o;
   return id != null && id.equals(actor.id);
 }

 @Override
 public int hashCode(){
   return getClass().hashCode();
 }
    
}
