package com.peliculas.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.peliculas.backend.model.UsuarioConectado;
import com.peliculas.backend.service.SalaService;

@RestController
@RequestMapping("/api/sala")
public class SalaController {

    @Autowired private SalaService salaService;

    @PostMapping("/unirse/{peliculaId}/{usuarioId}")
    public void unirse(@PathVariable Long peliculaId, @PathVariable Long usuarioId) {
        salaService.unirseASala(usuarioId, peliculaId);
    }

    @DeleteMapping("/salir/{peliculaId}/{usuarioId}")
    public void salir(@PathVariable Long peliculaId, @PathVariable Long usuarioId) {
        salaService.salirDeSala(usuarioId, peliculaId);
    }

    @GetMapping("/usuarios/{peliculaId}")
    public List<UsuarioConectado> usuarios(@PathVariable Long peliculaId) {
        return salaService.getUsuariosEnSala(peliculaId);
    }
}
