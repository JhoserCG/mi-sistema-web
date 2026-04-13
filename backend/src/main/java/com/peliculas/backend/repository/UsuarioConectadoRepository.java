package com.peliculas.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import com.peliculas.backend.model.UsuarioConectado;

public interface UsuarioConectadoRepository extends JpaRepository<UsuarioConectado, Long> {
    List<UsuarioConectado> findByPeliculaId(Long peliculaId);

    @Transactional
    void deleteByUsuarioIdAndPeliculaId(Long usuarioId, Long peliculaId);
}