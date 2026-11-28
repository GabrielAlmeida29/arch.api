package org.example.arch.controllers;

import lombok.RequiredArgsConstructor;

import org.example.arch.dtos.especificador.EspecificadorRequest;
import org.example.arch.dtos.especificador.EspecificadorResponse;
import org.example.arch.dtos.especificador.EspecificadorUpdateRequest;
import org.example.arch.services.EspecificadorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/especificadores")
@RequiredArgsConstructor
public class EspecificadorController {

    public final EspecificadorService service;

    @PostMapping("/salvar")
    public ResponseEntity<Void> salvar(@RequestBody EspecificadorRequest request) {
        service.salvar(request);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar(
            @PathVariable Long id, @RequestBody EspecificadorUpdateRequest request) {
        service.atualizar(id, request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<EspecificadorResponse>> buscarTodos() {
        return ResponseEntity.ok(service.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EspecificadorResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }
}
