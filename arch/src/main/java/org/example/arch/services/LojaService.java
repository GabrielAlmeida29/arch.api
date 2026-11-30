package org.example.arch.services;

import lombok.AllArgsConstructor;

import org.example.arch.dtos.loja.LojaRequest;
import org.example.arch.dtos.loja.LojaResponse;
import org.example.arch.dtos.loja.LojaResumeResponse;
import org.example.arch.dtos.loja.LojaUpdateRequest;
import org.example.arch.entities.Loja;
import org.example.arch.handler.exceptions.EnderecoInexistenteException;
import org.example.arch.handler.exceptions.LojaInexistenteException;
import org.example.arch.mappers.LojaMapper;
import org.example.arch.repositories.EnderecoRepository;
import org.example.arch.repositories.LojaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class LojaService {

    private final LojaRepository repository;
    private final EnderecoRepository enderecoRepository;
    private final LojaMapper mapper;

    public void salvar(LojaRequest request) {
        Loja loja = mapper.toEntity(request);
        if (request.getEnderecoId() != null) {
            loja.setEndereco(
                    enderecoRepository
                            .findById(request.getEnderecoId())
                            .orElseThrow(EnderecoInexistenteException::new));
        }
        repository.save(loja);
    }

    public void atualizar(Long id, LojaUpdateRequest request) {
        Loja loja = repository.findById(id).orElseThrow(LojaInexistenteException::new);
        mapper.copyToEntity(request, loja);
        if (request.getEnderecoId() != null) {
            loja.setEndereco(
                    enderecoRepository
                            .findById(request.getEnderecoId())
                            .orElseThrow(EnderecoInexistenteException::new));
        }
        repository.save(loja);
    }

    public void excluir(Long id) {
        Loja loja = repository.findById(id).orElseThrow(LojaInexistenteException::new);
        repository.delete(loja);
    }

    public Page<LojaResumeResponse> buscarTodos(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toResumeDto);
    }

    public LojaResponse buscarPorId(Long id) {
        Loja loja = repository.findById(id).orElseThrow(LojaInexistenteException::new);
        return mapper.toDto(loja);
    }
}
