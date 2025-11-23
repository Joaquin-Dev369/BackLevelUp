package com.tienda.repository;

import com.tienda.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // Para buscar por tu código en lugar del ID numérico
    Optional<Producto> findByCodigo(String codigo);

    // Para validar si existe antes de crear
    boolean existsByCodigo(String codigo);
}