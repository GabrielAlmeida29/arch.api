package org.example.arch.controllers;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.example.arch.dtos.admin.AdminRequest;
import org.example.arch.dtos.admin.AdminResponse;
import org.example.arch.dtos.admin.AdminResumeResponse;
import org.example.arch.dtos.admin.AdminUpdateRequest;
import org.example.arch.services.AdminService;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admins")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService service;

    @PostMapping("/salvar")
    public ResponseEntity<Void> salvar(@Valid @RequestBody AdminRequest request) {
        service.salvar(request);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar(
            @PathVariable Long id, @Valid @RequestBody AdminUpdateRequest request) {
        service.atualizar(id, request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<AdminResumeResponse>> buscarTodos(
            @ParameterObject Pageable pageable) {
        return ResponseEntity.ok(service.buscarTodos(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdminResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }
}
