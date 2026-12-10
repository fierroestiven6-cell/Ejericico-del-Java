package com.com.sena.sistema_gestion_academica.service;

import com.com.sena.sistema_gestion_academica.dto.AprendizRequest;
import com.com.sena.sistema_gestion_academica.model.Aprendiz;

import java.util.List;

public interface AprendizService {
    List<Aprendiz> findAll();
    Aprendiz findById(Long id);
    Aprendiz create(AprendizRequest request);
    Aprendiz update(Long id, AprendizRequest request);
    void delete(Long id);
    List<Aprendiz> search(String texto);
}
