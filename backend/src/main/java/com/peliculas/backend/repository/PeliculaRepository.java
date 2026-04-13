package com.peliculas.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.peliculas.backend.model.Pelicula;

public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {}