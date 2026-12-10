package com.com.sena.sistema_gestion_academica.controller;

import com.com.sena.sistema_gestion_academica.dto.ProgramaRequest;
import com.com.sena.sistema_gestion_academica.model.Programa;
import com.com.sena.sistema_gestion_academica.service.ProgramaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/programas")
public class ProgramaController {
    private final ProgramaService service;

    public ProgramaController(ProgramaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Programa> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Programa findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<Programa> create(@Valid @RequestBody ProgramaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public Programa update(@PathVariable Long id,
                           @Valid @RequestBody ProgramaRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
