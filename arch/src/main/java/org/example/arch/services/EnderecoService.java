package org.example.arch.services;

import lombok.AllArgsConstructor;
import org.example.arch.dtos.endereco.EnderecoRequest;
import org.example.arch.dtos.endereco.EnderecoResponse;
import org.example.arch.dtos.endereco.EnderecoUpdateRequest;
import org.example.arch.entities.Endereco;
import org.example.arch.mappers.EnderecoMapper;
import org.example.arch.repositories.EnderecoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class EnderecoService {

    public final EnderecoRepository repository;
    public final EnderecoMapper mapper;

    public void salvar(EnderecoRequest request){
        Endereco endereco = mapper.toEntity(request);
        repository.save(endereco);
    }

    public void atualizar(Long id, EnderecoUpdateRequest request){
        Endereco endereco = repository.findById(id).orElseThrow(RuntimeException::new);
        mapper.copyToEntity(request, endereco);
        repository.save(endereco);
    }

    public void excluir(Long id){
        repository.findById(id).orElseThrow(RuntimeException::new);
        repository.deleteById(id);
    }

    public List<EnderecoResponse> buscarTodos(){
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public EnderecoResponse buscarPorId(Long id){
        Endereco endereco = repository.findById(id).orElseThrow(RuntimeException::new);
        return mapper.toDto(endereco);
    }

}
