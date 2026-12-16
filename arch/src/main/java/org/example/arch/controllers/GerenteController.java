package org.example.arch.controllers;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.example.arch.dtos.gerente.GerenteRequest;
import org.example.arch.dtos.gerente.GerenteResponse;
import org.example.arch.dtos.gerente.GerenteResumeResponse;
import org.example.arch.dtos.gerente.GerenteUpdateRequest;
import org.example.arch.services.GerenteService;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/gerentes")
@RequiredArgsConstructor
public class GerenteController {

    public final GerenteService service;

    @PostMapping("/salvar")
    public ResponseEntity<Void> salvar(@Valid @RequestBody GerenteRequest request) {
        service.salvar(request);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar(
            @PathVariable Long id, @Valid @RequestBody GerenteUpdateRequest request) {
        service.atualizar(id, request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<GerenteResumeResponse>> buscarTodos(
            @ParameterObject Pageable pageable) {
        return ResponseEntity.ok(service.buscarTodos(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GerenteResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }
}
