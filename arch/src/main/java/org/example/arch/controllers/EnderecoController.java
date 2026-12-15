package org.example.arch.controllers;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;
import org.example.arch.dtos.endereco.*;
import org.example.arch.services.EnderecoService;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/enderecos")
@RequiredArgsConstructor
public class EnderecoController {

    public final EnderecoService service;

    @PostMapping("/salvar")
    public ResponseEntity<Void> salvar(@Valid @RequestBody EnderecoRequest request) {
        service.salvar(request);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar(
             @PathVariable Long id, @Valid @RequestBody EnderecoUpdateRequest request) {
        service.atualizar(id, request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<EnderecoResumeResponse>> buscarTodos(@ParameterObject EnderecoFiltro filtro,
            @ParameterObject Pageable pageable) {
        return ResponseEntity.ok(service.buscarTodos(filtro, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnderecoResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }
}
