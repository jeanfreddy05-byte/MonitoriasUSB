package com.example.demo.servicios;

import com.example.demo.entidades.usuario_entidad;
import com.example.demo.repositorios.usuario_repositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private usuario_repositorio usuarioRepositorio;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Optional<usuario_entidad> validarCredenciales(String username, String password) {
        Optional<usuario_entidad> usuarioOpt = usuarioRepositorio.findByUsername(username);
        
        if (usuarioOpt.isPresent()) {
            usuario_entidad usuario = usuarioOpt.get();
            // Comparar contraseña sin encriptar (para compatibilidad con datos existentes)
            // En producción, todas las contraseñas deberían estar encriptadas
            if (usuario.getPassword().equals(password) || 
                passwordEncoder.matches(password, usuario.getPassword())) {
                return Optional.of(usuario);
            }
        }
        return Optional.empty();
    }

    public void encriptarPassword(usuario_entidad usuario) {
        if (usuario.getPassword() != null && !usuario.getPassword().trim().isEmpty()) {
            // Solo encriptar si no está ya encriptada (BCrypt siempre empieza con $2a$ o $2b$)
            if (!usuario.getPassword().startsWith("$2a$") && !usuario.getPassword().startsWith("$2b$")) {
                usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
            }
        }
    }
}

