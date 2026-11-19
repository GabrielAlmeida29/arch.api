package org.example.arch.services;

import lombok.AllArgsConstructor;
import org.example.arch.dtos.service.LojaRequest;
import org.example.arch.dtos.service.LojaResponse;
import org.example.arch.dtos.service.LojaUpdateRequest;
import org.example.arch.entities.Contrato;
import org.example.arch.entities.Loja;
import org.example.arch.mappers.LojaMapper;
import org.example.arch.repositories.LojaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class LojaService {

    private final LojaRepository repository;
    private final LojaMapper mapper;

    public void salvar(LojaRequest request){
        Loja loja = mapper.toEntity(request);
        repository.save(loja);
    }

    public void atualizar(Long id, LojaUpdateRequest request){
        Loja loja = repository.findById(id).orElseThrow(RuntimeException::new);
        mapper.copyToEntity(request, loja);
        repository.save(loja);
    }

    public void excluir(Long id){
        Loja loja = repository.findById(id).orElseThrow(RuntimeException::new);
        repository.delete(loja);
    }

    public List<LojaResponse> buscarTodos(){
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public LojaResponse buscarPorId(Long id){
        Loja loja = repository.findById(id).orElseThrow(RuntimeException::new);
        return mapper.toDto(loja);
    }

}
