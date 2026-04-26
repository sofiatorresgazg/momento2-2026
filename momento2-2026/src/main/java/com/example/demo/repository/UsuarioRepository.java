package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.data.dto.mapper.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
