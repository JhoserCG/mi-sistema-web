package com.peliculas.backend.controller;

import com.peliculas.backend.model.Usuario;
import com.peliculas.backend.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired private UsuarioRepository repo;

    @PostMapping("/registro")
    public ResponseEntity<Usuario> registrar(@RequestBody Usuario u) {
        return ResponseEntity.ok(repo.save(u));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Usuario u) {
        return repo.findByEmailAndPassword(u.getEmail(), u.getPassword())
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.status(401).build());
    }
}