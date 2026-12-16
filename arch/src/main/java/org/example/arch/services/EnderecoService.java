package org.example.arch.services;

import lombok.AllArgsConstructor;
import org.example.arch.dtos.endereco.EnderecoFiltro;
import org.example.arch.dtos.endereco.EnderecoRequest;
import org.example.arch.dtos.endereco.EnderecoResponse;
import org.example.arch.dtos.endereco.EnderecoResumeResponse;
import org.example.arch.dtos.endereco.EnderecoUpdateRequest;
import org.example.arch.entities.Endereco;
import org.example.arch.handler.exceptions.RecursoNaoEncontradoException;
import org.example.arch.mappers.EnderecoMapper;
import org.example.arch.repositories.EnderecoRepository;
import org.example.arch.specifications.EnderecoSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EnderecoService {

    public final EnderecoRepository repository;
    public final EnderecoMapper mapper;

    public void salvar(EnderecoRequest request) {
        Endereco endereco = mapper.toEntity(request);
        repository.save(endereco);
    }

    public void atualizar(Long id, EnderecoUpdateRequest request) {
        Endereco endereco = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Endereço não encontrado"));
        mapper.copyToEntity(request, endereco);
        repository.save(endereco);
    }

    public void excluir(Long id) {
        repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Endereço não encontrado"));
        repository.deleteById(id);
    }

    public Page<EnderecoResumeResponse> buscarTodos(EnderecoFiltro filtro, Pageable pageable) {
        return repository.findAll(EnderecoSpecification.comFiltro(filtro), pageable).map(mapper::toResumeDto);
    }

    public EnderecoResponse buscarPorId(Long id) {
        Endereco endereco = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Endereço não encontrado"));
        return mapper.toDto(endereco);
    }
}
