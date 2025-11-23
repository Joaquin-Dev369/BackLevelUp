package com.tienda.repository;

import com.tienda.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    // Para buscar si la categoría ya existe
    Optional<Categoria> findByNombre(String nombre);
}