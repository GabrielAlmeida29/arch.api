package org.example.arch.controllers;

import lombok.RequiredArgsConstructor;
import org.example.arch.dtos.endereco.EnderecoRequest;
import org.example.arch.dtos.endereco.EnderecoResponse;
import org.example.arch.dtos.endereco.EnderecoUpdateRequest;
import org.example.arch.entities.Endereco;
import org.example.arch.services.EnderecoService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/enderecos")
@RequiredArgsConstructor
public class EnderecoController {

    public final EnderecoService service;

    @PostMapping("/salvar")
    public ResponseEntity<Void> salvar (@RequestBody EnderecoRequest request){
        service.salvar(request);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar(@PathVariable Long id, @RequestBody EnderecoUpdateRequest request){
        service.atualizar(id, request);
        return ResponseEntity.ok().build();
    }


}
