package com.tienda.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(unique = true, nullable = false)
    private String email; // Validaremos que no se repita

    @Column(nullable = false)
    private String password;

    private Integer edad;

    // Definición de Roles según el modelo RBAC del PDF (Admin, Vendedor, Cliente)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Rol rol;

    public enum Rol {
        ADMIN,
        VENDEDOR,
        CLIENTE
    }
}