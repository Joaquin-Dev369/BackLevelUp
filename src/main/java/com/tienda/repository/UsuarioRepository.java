package com.tienda.repository;

import com.tienda.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Mét0do para buscar usuario por email
    Optional<Usuario> findByEmail(String email);

    // Mét0do para verificar si un email ya existe antes de registrar
    boolean existsByEmail(String email);
}