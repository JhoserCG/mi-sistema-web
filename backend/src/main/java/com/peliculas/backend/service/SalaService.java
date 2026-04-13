package com.peliculas.backend.service;

import com.peliculas.backend.model.*;
import com.peliculas.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class SalaService {

    @Autowired private UsuarioConectadoRepository ucRepo;
    @Autowired private UsuarioRepository usuarioRepo;
    @Autowired private PeliculaRepository peliculaRepo;
    @Autowired private SimpMessagingTemplate messagingTemplate;

    @Transactional
    public void unirseASala(Long usuarioId, Long peliculaId) {
        Usuario usuario = usuarioRepo.findById(usuarioId).orElseThrow();
        Pelicula pelicula = peliculaRepo.findById(peliculaId).orElseThrow();

        UsuarioConectado uc = new UsuarioConectado();
        uc.setUsuario(usuario);
        uc.setPelicula(pelicula);
        ucRepo.save(uc);

        // Enviar notificación WebSocket a todos en la sala
        messagingTemplate.convertAndSend(
            "/topic/sala/" + peliculaId,
            "El usuario " + usuario.getNombre() + " se ha unido"
        );
    }

    @Transactional
    public void salirDeSala(Long usuarioId, Long peliculaId) {
        Usuario usuario = usuarioRepo.findById(usuarioId).orElseThrow();
        ucRepo.deleteByUsuarioIdAndPeliculaId(usuarioId, peliculaId);

        messagingTemplate.convertAndSend(
            "/topic/sala/" + peliculaId,
            "El usuario " + usuario.getNombre() + " ha salido"
        );
    }

    public List<UsuarioConectado> getUsuariosEnSala(Long peliculaId) {
        return ucRepo.findByPeliculaId(peliculaId);
    }
}