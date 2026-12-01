package org.example.arch.services;

import lombok.RequiredArgsConstructor;

import org.example.arch.dtos.usuario.UsuarioRequest;
import org.example.arch.dtos.usuario.UsuarioResponse;
import org.example.arch.dtos.usuario.UsuarioResumeResponse;
import org.example.arch.dtos.usuario.UsuarioUpdateRequest;
import org.example.arch.entities.Usuario;
import org.example.arch.handler.exceptions.RecursoNaoEncontradoException;
import org.example.arch.mappers.UsuarioMapper;
import org.example.arch.repositories.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UserRepository repository;
    private final UsuarioMapper mapper;

    public void salvar(UsuarioRequest request) {
        Usuario usuario = mapper.toEntity(request);
        repository.save(usuario);
    }

    public void atualizar(Long id, UsuarioUpdateRequest request) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));
        mapper.copyToEntity(request, usuario);
        repository.save(usuario);
    }

    public void excluir(Long id) {
        repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));
        repository.deleteById(id);
    }

    public Page<UsuarioResumeResponse> buscarTodos(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toResumeDto);
    }

    public UsuarioResponse buscarPorId(Long id) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));
        return mapper.toDto(usuario);
    }
}
