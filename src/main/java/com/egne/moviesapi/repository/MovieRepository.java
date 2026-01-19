package com.egne.moviesapi.repository;

import com.egne.moviesapi.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    
}

// interface, mitte class-Spring rakendab selle
//extends- ütleb Springile: ma töötan Movie entityga, Movie primary key tüüp on Long 
