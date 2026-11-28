package org.example.arch.controllers;

import lombok.RequiredArgsConstructor;

import org.example.arch.dtos.gerente.GerenteRequest;
import org.example.arch.dtos.gerente.GerenteResponse;
import org.example.arch.dtos.gerente.GerenteUpdateRequest;
import org.example.arch.services.GerenteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/gerentes")
@RequiredArgsConstructor
public class GerenteController {

    public final GerenteService service;

    @PostMapping("/salvar")
    public ResponseEntity<Void> salvar(@RequestBody GerenteRequest request) {
        service.salvar(request);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar(
            @PathVariable Long id, @RequestBody GerenteUpdateRequest request) {
        service.atualizar(id, request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<GerenteResponse>> buscarTodos() {
        return ResponseEntity.ok(service.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GerenteResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }
}
