package org.example.arch.services;

import lombok.RequiredArgsConstructor;
import org.example.arch.dtos.ponto.*;
import org.example.arch.entities.Ponto;
import org.example.arch.handler.exceptions.RecursoNaoEncontradoException;
import org.example.arch.mappers.PontoMapper;
import org.example.arch.repositories.EspecificadorRepository;
import org.example.arch.repositories.PontoRepository;
import org.example.arch.specifications.PontoSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PontoService {

    private final PontoRepository repository;
    private final EspecificadorRepository especificadorRepository;
    private final PontoMapper mapper;

    public void salvar(PontoRequest request) {
        Ponto ponto = mapper.toEntity(request);
        ponto.setEspecificador(
                especificadorRepository
                        .findById(request.getEspecificadorId())
                        .orElseThrow(() -> new RecursoNaoEncontradoException("Especificador não encontrado")));
        repository.save(ponto);
    }

    public void atualizar(Long id, PontoUpdateRequest request) {
        Ponto ponto = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Ponto não encontrado"));
        mapper.copyToEntity(request, ponto);
        if (request.getEspecificadorId() != null) {
            ponto.setEspecificador(
                    especificadorRepository
                            .findById(request.getEspecificadorId())
                            .orElseThrow(() -> new RecursoNaoEncontradoException("Especificador não encontrado")));
        }
        repository.save(ponto);
    }

    public void excluir(Long id) {
        repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Ponto não encontrado"));
        repository.deleteById(id);
    }

    public Page<PontoResumeResponse> buscarTodos(PontoFiltro filtro, Pageable pageable) {
        return repository.findAll(PontoSpecification.comFiltro(filtro), pageable).map(mapper::toResumeDto);
    }

    public PontoResponse buscarPorId(Long id) {
        Ponto ponto = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Ponto não encontrado"));
        return mapper.toDto(ponto);
    }
}
