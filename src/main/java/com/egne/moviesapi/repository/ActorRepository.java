package com.egne.moviesapi.repository;

import com.egne.moviesapi.entity.Actor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActorRepository extends JpaRepository<Actor, Long>{

    Page<Actor> findByNameContainingIgnoreCase(String name, Pageable pageable);

}

// sellega saan (save, findAll, findById, deleteById)


