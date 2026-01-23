package com.egne.moviesapi.repository;

import com.egne.moviesapi.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;   //Pageable- pagination töötab automaatselt


public interface MovieRepository extends JpaRepository<Movie, Long> {

    Page<Movie> findByTitleContainingIgnoreCase(String title, Pageable pageable);    //pagination, otsi filmi pealkirja järgi
    
}

// interface, mitte class-Spring rakendab selle
//extends- ütleb Springile: ma töötan Movie entityga, Movie primary key tüüp on Long 
