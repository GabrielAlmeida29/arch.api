package org.example.arch.services;

import lombok.RequiredArgsConstructor;
import org.example.arch.dtos.especificador.EspecificadorFiltro;
import org.example.arch.dtos.especificador.EspecificadorRequest;
import org.example.arch.dtos.especificador.EspecificadorResponse;
import org.example.arch.dtos.especificador.EspecificadorResumeResponse;
import org.example.arch.dtos.especificador.EspecificadorUpdateRequest;
import org.example.arch.entities.Especificador;
import org.example.arch.handler.exceptions.RecursoNaoEncontradoException;
import org.example.arch.mappers.EspecificadorMapper;
import org.example.arch.repositories.EnderecoRepository;
import org.example.arch.repositories.EspecificadorRepository;
import org.example.arch.specifications.EspecificadorSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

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
                            .orElseThrow(() -> new RecursoNaoEncontradoException("Endereço não encontrado")));
        }
        repository.save(especificador);
    }

    public void atualizar(Long id, EspecificadorUpdateRequest request) {
        Especificador especificador = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Especificador não encontrado"));
        mapper.copyToEntity(request, especificador);
        if (request.getEnderecoId() != null) {
            especificador.setEndereco(
                    enderecoRepository
                            .findById(request.getEnderecoId())
                            .orElseThrow(() -> new RecursoNaoEncontradoException("Endereço não encontrado")));
        }
        repository.save(especificador);
    }

    public void excluir(Long id) {
        repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Especificador não encontrado"));
        repository.deleteById(id);
    }

    public Page<EspecificadorResumeResponse> buscarTodos(EspecificadorFiltro filtro, Pageable pageable) {
        return repository.findAll(EspecificadorSpecification.comFiltro(filtro), pageable).map(mapper::toResumeDto);
    }

    public EspecificadorResponse buscarPorId(Long id) {
        Especificador especificador = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Especificador não encontrado"));
        return mapper.toDto(especificador);
    }
}
