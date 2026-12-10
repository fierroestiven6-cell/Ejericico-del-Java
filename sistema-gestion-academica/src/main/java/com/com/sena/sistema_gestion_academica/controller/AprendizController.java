package com.com.sena.sistema_gestion_academica.controller;

import com.com.sena.sistema_gestion_academica.dto.AprendizRequest;
import com.com.sena.sistema_gestion_academica.model.Aprendiz;
import com.com.sena.sistema_gestion_academica.service.AprendizService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aprendices")
public class AprendizController {
    private final AprendizService service;

    public AprendizController(AprendizService service) {
        this.service = service;
    }

    @GetMapping
    public List<Aprendiz> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Aprendiz findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<Aprendiz> create(@Valid @RequestBody AprendizRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public Aprendiz update(@PathVariable Long id,
                           @Valid @RequestBody AprendizRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/buscar")
    public List<Aprendiz> search(@RequestParam("texto") String texto) {
        return service.search(texto);
    }
}
