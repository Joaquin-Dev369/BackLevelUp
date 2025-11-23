package com.tienda.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //código debe ser único,
    @Column(nullable = false, unique = true)
    private String codigo;

    @Column(nullable = false)
    private String nombre;

    private String img; // Guardamos la ruta

    @Column(nullable = false)
    private Long precio; // Usamos Long para pesos chilenos

    @Column(nullable = false)
    private Integer stock;

    @Column(length = 1000) // Permitimos descripciones largas
    private String descripcion;

    // RELACIÓN: Un producto pertenece a una Categoría
    @ManyToOne(optional = false) // No puede existir producto sin categoría
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;
}