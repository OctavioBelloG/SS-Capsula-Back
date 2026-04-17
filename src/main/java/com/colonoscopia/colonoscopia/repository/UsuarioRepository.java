package com.colonoscopia.colonoscopia.repository;

import com.colonoscopia.colonoscopia.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
}

