package com.example.demo.repository.service;

import com.example.demo.data.dto.UsuarioDTO;
import com.example.demo.data.dto.mapper.model.Usuario;
import com.example.demo.data.dto.mapper.model.UsuarioMapper;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final UsuarioMapper mapper;

    public UsuarioService(UsuarioRepository repository, UsuarioMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public UsuarioDTO guardar(UsuarioDTO dto) {
        Usuario usuario = mapper.toEntity(dto);
        Usuario guardado = repository.save(usuario);
        return mapper.toDTO(guardado);
    }

    public List<Usuario> listar() {
        return repository.findAll();
    }
}