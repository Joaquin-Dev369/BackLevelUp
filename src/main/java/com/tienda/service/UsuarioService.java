package com.tienda.service;

import com.tienda.model.Usuario;
import com.tienda.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Usuario registrarUsuario(Usuario usuario) {
        // 1. Validar si el email existe
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new RuntimeException("El correo electrónico ya está registrado.");
        }

        // 2. Encriptar la contraseña
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));

        // 3. Asignación automática de Roles
        if (usuario.getRol() == null) {
            if (usuario.getEmail().equals("admin@levelup.com") ||
                    usuario.getEmail().equals("exsairs@gmail.com")) {
                usuario.setRol(Usuario.Rol.ADMIN);
            } else {
                usuario.setRol(Usuario.Rol.CLIENTE);
            }
        }

        // 4. Lógica de "Edad"
        if (usuario.getEdad() == null) {
            usuario.setEdad(18);
        }

        return usuarioRepository.save(usuario);
    }
}