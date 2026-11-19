package org.example.arch.controllers;

import lombok.RequiredArgsConstructor;
import org.example.arch.dtos.admin.AdminRequest;
import org.example.arch.dtos.admin.AdminResponse;
import org.example.arch.dtos.admin.AdminUpdateRequest;
import org.example.arch.services.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admins")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService service;

    @PostMapping("/salvar")
    public ResponseEntity<Void> salvar(@RequestBody AdminRequest request){
        service.salvar(request);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar(@PathVariable Long id, @RequestBody AdminUpdateRequest request){
        service.atualizar(id, request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id){
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<AdminResponse>> buscarTodos(){
        return ResponseEntity.ok(service.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdminResponse> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarPorId(id));
    }

}
