package com.example.demo.servicios;

import com.example.demo.entidades.cita_entidad;
import com.example.demo.repositorios.cita_repositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class cita_servicio {

    @Autowired
    private cita_repositorio repoCita;

    public List<cita_entidad> obtenerTodasLasCitas() {
        return repoCita.findAllByOrderByFechaCreacionDesc();
    }

    public cita_entidad guardarCita(cita_entidad cita) {
        if (cita.getFechaCreacion() == null) {
            cita.setFechaCreacion(LocalDateTime.now());
        }
        return repoCita.save(cita);
    }

    public List<cita_entidad> obtenerCitasPorMonitor(Integer idMonitor) {
        return repoCita.findByIdMonitor(idMonitor);
    }

    public void eliminarCita(Integer idCita) {
        repoCita.deleteById(idCita);
    }

}

