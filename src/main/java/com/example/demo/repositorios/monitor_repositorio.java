package com.example.demo.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entidades.monitor_entidad;
import java.util.List;

public interface monitor_repositorio extends JpaRepository<monitor_entidad, Integer> {

    boolean existsByIdUsuario(Integer idUsuario);

    List<monitor_entidad> findByNombreContainingIgnoreCase(String nombre);
    List<monitor_entidad> findByMateriasContainingIgnoreCase(String materia);

}

