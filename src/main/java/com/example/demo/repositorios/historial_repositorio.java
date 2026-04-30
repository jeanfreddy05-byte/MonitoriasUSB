package com.example.demo.repositorios;

import com.example.demo.entidades.historial_entidad;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface historial_repositorio extends JpaRepository<historial_entidad, Integer> {
    List<historial_entidad> findByIdUsuarioEstudiante(int idUsuarioEstudiante);
    List<historial_entidad> findByIdUsuarioMonitor(int idUsuarioMonitor);
}

