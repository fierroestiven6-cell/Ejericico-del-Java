package com.com.sena.sistema_gestion_academica.repository;

import com.com.sena.sistema_gestion_academica.model.Programa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProgramaRepository extends JpaRepository<Programa, Long> {
    Optional<Programa> findByCodigo(String codigo);
}
