package com.example.demo.repositorios;

import com.example.demo.entidades.usuario_entidad;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface usuario_repositorio extends JpaRepository<usuario_entidad, Integer> {

    // Buscar todos los usuarios que tengan un rol específico
    List<usuario_entidad> findByRol(usuario_entidad.Rol rol);
    
    // Buscar usuario por username
    java.util.Optional<usuario_entidad> findByUsername(String username);

}

