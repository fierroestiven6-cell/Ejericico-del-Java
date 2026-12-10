package com.com.sena.sistema_gestion_academica.service;

import com.com.sena.sistema_gestion_academica.dto.AprendizRequest;
import com.com.sena.sistema_gestion_academica.exception.DuplicateResourceException;
import com.com.sena.sistema_gestion_academica.exception.ResourceNotFoundException;
import com.com.sena.sistema_gestion_academica.model.Aprendiz;
import com.com.sena.sistema_gestion_academica.repository.AprendizRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AprendizServiceImpl implements AprendizService {
    private final AprendizRepository repository;

    public AprendizServiceImpl(AprendizRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Aprendiz> findAll() {
        return repository.findAll();
    }

    @Override
    public Aprendiz findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aprendiz no encontrado"));
    }

    @Override
    @Transactional
    public Aprendiz create(AprendizRequest request) {
        ensureDocumentAvailable(request.getDocumento(), null);
        Aprendiz aprendiz = new Aprendiz();
        apply(aprendiz, request);
        return repository.save(aprendiz);
    }

    @Override
    @Transactional
    public Aprendiz update(Long id, AprendizRequest request) {
        Aprendiz aprendiz = findById(id);
        ensureDocumentAvailable(request.getDocumento(), id);
        apply(aprendiz, request);
        return repository.save(aprendiz);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Aprendiz aprendiz = findById(id);
        repository.delete(aprendiz);
    }

    @Override
    public List<Aprendiz> search(String texto) {
        return repository.buscarPorNombreApellidoDocumento(texto);
    }

    private void ensureDocumentAvailable(String documento, Long id) {
        repository.findByDocumento(documento).ifPresent(existing -> {
            if (!existing.getId().equals(id)) {
                throw new DuplicateResourceException("El documento ya está registrado");
            }
        });
    }

    private void apply(Aprendiz aprendiz, AprendizRequest request) {
        aprendiz.setDocumento(request.getDocumento());
        aprendiz.setNombres(request.getNombres());
        aprendiz.setApellidos(request.getApellidos());
        aprendiz.setCorreo(request.getCorreo());
        aprendiz.setTelefono(request.getTelefono());
        aprendiz.setFechaNacimiento(request.getFechaNacimiento());
        aprendiz.setCiudad(request.getCiudad());
        aprendiz.setEstado(request.getEstado());
    }
}
