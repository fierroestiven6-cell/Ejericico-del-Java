package com.com.sena.sistema_gestion_academica.service;

import com.com.sena.sistema_gestion_academica.dto.ProgramaRequest;
import com.com.sena.sistema_gestion_academica.exception.DuplicateResourceException;
import com.com.sena.sistema_gestion_academica.exception.ResourceNotFoundException;
import com.com.sena.sistema_gestion_academica.model.Programa;
import com.com.sena.sistema_gestion_academica.repository.ProgramaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProgramaServiceImpl implements ProgramaService {
    private final ProgramaRepository repository;

    public ProgramaServiceImpl(ProgramaRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Programa> findAll() {
        return repository.findAll();
    }

    @Override
    public Programa findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Programa no encontrado"));
    }

    @Override
    @Transactional
    public Programa create(ProgramaRequest request) {
        ensureCodeAvailable(request.getCodigo(), null);
        Programa programa = new Programa();
        apply(programa, request);
        return repository.save(programa);
    }

    @Override
    @Transactional
    public Programa update(Long id, ProgramaRequest request) {
        Programa programa = findById(id);
        ensureCodeAvailable(request.getCodigo(), id);
        apply(programa, request);
        return repository.save(programa);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Programa programa = findById(id);
        repository.delete(programa);
    }

    private void ensureCodeAvailable(String codigo, Long id) {
        repository.findByCodigo(codigo).ifPresent(existing -> {
            if (!existing.getId().equals(id)) {
                throw new DuplicateResourceException("El código del programa ya está registrado");
            }
        });
    }

    private void apply(Programa programa, ProgramaRequest request) {
        programa.setNombre(request.getNombre());
        programa.setCodigo(request.getCodigo());
        programa.setNivel(request.getNivel());
        programa.setDuracion(request.getDuracion());
        programa.setEstado(request.getEstado());
    }
}
