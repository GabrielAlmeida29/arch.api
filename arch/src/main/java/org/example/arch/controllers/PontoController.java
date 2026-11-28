package org.example.arch.controllers;

import lombok.RequiredArgsConstructor;

import org.example.arch.dtos.ponto.PontoRequest;
import org.example.arch.dtos.ponto.PontoResponse;
import org.example.arch.dtos.ponto.PontoUpdateRequest;
import org.example.arch.services.PontoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pontos")
@RequiredArgsConstructor
public class PontoController {

    public final PontoService service;

    @PostMapping("/salvar")
    public ResponseEntity<Void> salvar(@RequestBody PontoRequest request) {
        service.salvar(request);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar(
            @PathVariable Long id, @RequestBody PontoUpdateRequest request) {
        service.atualizar(id, request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<PontoResponse>> buscarTodos() {
        return ResponseEntity.ok(service.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PontoResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }
}
