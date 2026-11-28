package org.example.arch.services;

import lombok.RequiredArgsConstructor;

import org.example.arch.dtos.especificador.EspecificadorRequest;
import org.example.arch.dtos.especificador.EspecificadorResponse;
import org.example.arch.dtos.especificador.EspecificadorUpdateRequest;
import org.example.arch.entities.Especificador;
import org.example.arch.mappers.EspecificadorMapper;
import org.example.arch.repositories.EnderecoRepository;
import org.example.arch.repositories.EspecificadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EspecificadorService {

    private final EspecificadorRepository repository;
    private final EnderecoRepository enderecoRepository;
    private final EspecificadorMapper mapper;

    public void salvar(EspecificadorRequest request) {
        Especificador especificador = mapper.toEntity(request);
        if (request.getEnderecoId() != null) {
            especificador.setEndereco(
                    enderecoRepository
                            .findById(request.getEnderecoId())
                            .orElseThrow(RuntimeException::new));
        }
        repository.save(especificador);
    }

    public void atualizar(Long id, EspecificadorUpdateRequest request) {
        Especificador especificador = repository.findById(id).orElseThrow(RuntimeException::new);
        mapper.copyToEntity(request, especificador);
        if (request.getEnderecoId() != null) {
            especificador.setEndereco(
                    enderecoRepository
                            .findById(request.getEnderecoId())
                            .orElseThrow(RuntimeException::new));
        }
        repository.save(especificador);
    }

    public void excluir(Long id) {
        repository.findById(id).orElseThrow(RuntimeException::new);
        repository.deleteById(id);
    }

    public List<EspecificadorResponse> buscarTodos() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    public EspecificadorResponse buscarPorId(Long id) {
        Especificador especificador = repository.findById(id).orElseThrow(RuntimeException::new);
        return mapper.toDto(especificador);
    }
}
