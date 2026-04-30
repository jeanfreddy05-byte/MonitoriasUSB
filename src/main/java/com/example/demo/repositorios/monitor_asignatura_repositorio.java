package com.example.demo.repositorios;

import com.example.demo.entidades.monitor_asignatura_entidad;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface monitor_asignatura_repositorio extends JpaRepository<monitor_asignatura_entidad, Integer> {
    List<monitor_asignatura_entidad> findByIdUsuarioMonitor(int idUsuarioMonitor);
    List<monitor_asignatura_entidad> findByIdAsignatura(int idAsignatura);
}

