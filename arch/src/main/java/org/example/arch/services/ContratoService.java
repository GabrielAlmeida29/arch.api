package org.example.arch.services;

import lombok.RequiredArgsConstructor;
import org.example.arch.dtos.admin.AdminUpdateRequest;
import org.example.arch.dtos.contrato.ContratoRequest;
import org.example.arch.dtos.contrato.ContratoResponse;
import org.example.arch.dtos.contrato.ContratoUpdateRequest;
import org.example.arch.entities.Admin;
import org.example.arch.entities.Contrato;
import org.example.arch.mappers.ContratoMapper;
import org.example.arch.repositories.ContratoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratoService {

    private final ContratoRepository repository;
    private final ContratoMapper mapper;

    public void salvar(ContratoRequest request){
        Contrato contrato = mapper.toEntity(request);
        repository.save(contrato);
    }

    public void atualizar(Long id, ContratoUpdateRequest request){
        Contrato contrato = repository.findById(id)
                .orElseThrow(RuntimeException::new);
        mapper.copyToEntity(request, contrato);
        repository.save(contrato);
    }

    public void excluir(Long id){
        repository.findById(id)
                .orElseThrow(RuntimeException::new);
        repository.deleteById(id);
    }

    public List<ContratoResponse> buscarTodos(){
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public ContratoResponse buscarPorId(Long id){
        Contrato contrato = repository.findById(id)
                .orElseThrow(RuntimeException::new);
        return mapper.toDto(contrato);
    }

}
