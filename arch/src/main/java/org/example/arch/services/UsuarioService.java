package org.example.arch.services;

import lombok.RequiredArgsConstructor;
import org.example.arch.dtos.usuario.UsuarioRequest;
import org.example.arch.dtos.usuario.UsuarioResponse;
import org.example.arch.dtos.usuario.UsuarioUpdateRequest;
import org.example.arch.entities.Usuario;
import org.example.arch.mappers.UsuarioMapper;
import org.example.arch.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UserRepository repository;
    private final UsuarioMapper mapper;

    public void salvar(UsuarioRequest request){
        Usuario usuario = mapper.toEntity(request);
        repository.save(usuario);
    }

    public void atualizar(Long id, UsuarioUpdateRequest request){
        Usuario usuario = repository.findById(id)
                .orElseThrow(RuntimeException::new);
        mapper.copyToEntity(request, usuario);
        repository.save(usuario);
    }

    public void excluir(Long id){
        repository.findById(id)
                .orElseThrow(RuntimeException::new);
        repository.deleteById(id);
    }

    public List<UsuarioResponse> buscarTodos(){
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public UsuarioResponse buscarPorId(Long id){
        Usuario usuario = repository.findById(id)
                .orElseThrow(RuntimeException::new);
        return mapper.toDto(usuario);
    }

}
