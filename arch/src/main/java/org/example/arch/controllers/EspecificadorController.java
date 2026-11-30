package org.example.arch.controllers;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.example.arch.dtos.especificador.EspecificadorRequest;
import org.example.arch.dtos.especificador.EspecificadorResponse;
import org.example.arch.dtos.especificador.EspecificadorResumeResponse;
import org.example.arch.dtos.especificador.EspecificadorUpdateRequest;
import org.example.arch.services.EspecificadorService;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/especificadores")
@RequiredArgsConstructor
public class EspecificadorController {

    public final EspecificadorService service;

    @PostMapping("/salvar")
    public ResponseEntity<Void> salvar(@Valid @RequestBody EspecificadorRequest request) {
        service.salvar(request);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar(
            @PathVariable Long id, @Valid @RequestBody EspecificadorUpdateRequest request) {
        service.atualizar(id, request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<EspecificadorResumeResponse>> buscarTodos(
            @ParameterObject Pageable pageable) {
        return ResponseEntity.ok(service.buscarTodos(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EspecificadorResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }
}
