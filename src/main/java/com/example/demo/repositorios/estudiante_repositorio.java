package com.example.demo.repositorios;

import com.example.demo.entidades.estudiante_entidad;
import org.springframework.data.jpa.repository.JpaRepository;

public interface estudiante_repositorio extends JpaRepository<estudiante_entidad, Integer> {
}

