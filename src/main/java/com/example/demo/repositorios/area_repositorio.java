package com.example.demo.repositorios;

import com.example.demo.entidades.area_entidad;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface area_repositorio extends JpaRepository<area_entidad, Integer> {
    List<area_entidad> findByIdCarrera(int idCarrera);
}

