package org.example.arch.services;

import lombok.AllArgsConstructor;
import org.example.arch.dtos.loja.*;
import org.example.arch.entities.Loja;
import org.example.arch.handler.exceptions.RecursoNaoEncontradoException;
import org.example.arch.mappers.LojaMapper;
import org.example.arch.repositories.EnderecoRepository;
import org.example.arch.repositories.LojaRepository;
import org.example.arch.specifications.LojaSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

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
                            .orElseThrow(() -> new RecursoNaoEncontradoException("Endereço não encontrado")));
        }
        repository.save(loja);
    }

    public void atualizar(Long id, LojaUpdateRequest request) {
        Loja loja = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Loja não encontrada"));
        mapper.copyToEntity(request, loja);
        if (request.getEnderecoId() != null) {
            loja.setEndereco(
                    enderecoRepository
                            .findById(request.getEnderecoId())
                            .orElseThrow(() -> new RecursoNaoEncontradoException("Endereço não encontrado")));
        }
        repository.save(loja);
    }

    public void excluir(Long id) {
        Loja loja = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Loja não encontrada"));
        repository.delete(loja);
    }

    public Page<LojaResumeResponse> buscarTodos(LojaFiltro filtro, Pageable pageable) {
        return repository
                .buscar(
                        filtro.getId(),
                        filtro.getNome(),
                        filtro.getCnpj(),
                        filtro.getEmail(),
                        filtro.getAtivo(),
                        filtro.getEnderecoId(),
                        pageable)
                .map(mapper::toResumeDto);
    }

    public LojaResponse buscarPorId(Long id) {
        Loja loja = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Loja não encontrada"));
        return mapper.toDto(loja);
    }
}
