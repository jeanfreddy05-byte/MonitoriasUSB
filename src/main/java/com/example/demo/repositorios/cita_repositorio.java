package com.example.demo.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entidades.cita_entidad;
import java.util.List;

public interface cita_repositorio extends JpaRepository<cita_entidad, Integer> {

    List<cita_entidad> findAllByOrderByFechaCreacionDesc();

    List<cita_entidad> findByIdMonitor(Integer idMonitor);

    List<cita_entidad> findByNombreEstudianteContainingIgnoreCase(String nombreEstudiante);

}

