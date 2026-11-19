package org.example.arch.controllers;

import lombok.RequiredArgsConstructor;
import org.example.arch.dtos.contrato.ContratoRequest;
import org.example.arch.dtos.contrato.ContratoResponse;
import org.example.arch.dtos.contrato.ContratoUpdateRequest;
import org.example.arch.dtos.service.LojaRequest;
import org.example.arch.dtos.service.LojaResponse;
import org.example.arch.dtos.service.LojaUpdateRequest;
import org.example.arch.services.ContratoService;
import org.example.arch.services.LojaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lojas")
@RequiredArgsConstructor
public class LojaController {

    public final LojaService service;

    @PostMapping("/salvar")
    public ResponseEntity<Void> salvar(@RequestBody LojaRequest request){
        service.salvar(request);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar(@PathVariable Long id, @RequestBody LojaUpdateRequest request){
        service.atualizar(id, request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id){
        service.excluir(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<LojaResponse>> buscarTodos(){
        return ResponseEntity.ok(service.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LojaResponse> buscarPorId(@PathVariable Long id){
        return  ResponseEntity.ok(service.buscarPorId(id));
    }

}
