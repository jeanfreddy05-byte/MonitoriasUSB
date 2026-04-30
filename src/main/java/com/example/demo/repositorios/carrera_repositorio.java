package com.example.demo.repositorios;

import com.example.demo.entidades.carrera_entidad;
import org.springframework.data.jpa.repository.JpaRepository;

public interface carrera_repositorio extends JpaRepository<carrera_entidad, Integer> {
}

