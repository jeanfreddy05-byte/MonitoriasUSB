package com.example.demo.repositorios;

import com.example.demo.entidades.asignatura_entidad;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface asignatura_repositorio extends JpaRepository<asignatura_entidad, Integer> {
    List<asignatura_entidad> findByIdArea(int idArea);
}

