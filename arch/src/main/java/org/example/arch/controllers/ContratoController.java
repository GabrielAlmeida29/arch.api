package org.example.arch.controllers;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;
import org.example.arch.dtos.contrato.ContratoFiltro;
import org.example.arch.dtos.contrato.ContratoRequest;
import org.example.arch.dtos.contrato.ContratoResponse;
import org.example.arch.dtos.contrato.ContratoResumeResponse;
import org.example.arch.dtos.contrato.ContratoUpdateRequest;
import org.example.arch.services.ContratoService;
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
@RequestMapping("/contratos")
@RequiredArgsConstructor
public class ContratoController {

    public final ContratoService service;

    @PostMapping("/salvar")
    public ResponseEntity<Void> salvar(@Valid @RequestBody ContratoRequest request) {
        service.salvar(request);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar(
            @PathVariable Long id, @Valid @RequestBody ContratoUpdateRequest request) {
        service.atualizar(id, request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<ContratoResumeResponse>> buscarTodos(@ParameterObject ContratoFiltro filtro,
            @ParameterObject Pageable pageable) {
        return ResponseEntity.ok(service.buscarTodos(filtro, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContratoResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }
}
