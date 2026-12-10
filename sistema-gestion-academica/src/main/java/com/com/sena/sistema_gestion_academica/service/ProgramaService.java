package com.com.sena.sistema_gestion_academica.service;

import com.com.sena.sistema_gestion_academica.dto.ProgramaRequest;
import com.com.sena.sistema_gestion_academica.model.Programa;

import java.util.List;

public interface ProgramaService {
    List<Programa> findAll();
    Programa findById(Long id);
    Programa create(ProgramaRequest request);
    Programa update(Long id, ProgramaRequest request);
    void delete(Long id);
}
