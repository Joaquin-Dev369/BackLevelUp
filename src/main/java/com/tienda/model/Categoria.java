package com.tienda.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "categorias")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // El nombre debe ser único para no tener cosas repetidas dos veces
    @Column(nullable = false, unique = true)
    private String nombre;
}