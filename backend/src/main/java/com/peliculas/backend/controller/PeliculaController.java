package com.peliculas.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.peliculas.backend.model.Pelicula;
import com.peliculas.backend.repository.PeliculaRepository;

@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    @Autowired private PeliculaRepository repo;

    @GetMapping
    public List<Pelicula> listar() {
        return repo.findAll();
    }
}