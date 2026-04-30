package com.example.demo.servicios;

import com.example.demo.entidades.monitor_entidad;
import com.example.demo.entidades.usuario_entidad;
import com.example.demo.repositorios.carrera_repositorio;
import com.example.demo.repositorios.monitor_repositorio;
import com.example.demo.repositorios.usuario_repositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class monitor_servicio {

    @Autowired
    private monitor_repositorio repoMon;

    @Autowired
    private usuario_repositorio repoUser;

    @Autowired
    private carrera_repositorio repoCarrera;

    public List<monitor_entidad> obtenerMonitores() {

        List<usuario_entidad> usuariosMonitor =
                repoUser.findByRol(usuario_entidad.Rol.MONITOR);

        for (usuario_entidad user : usuariosMonitor) {

            if (!repoMon.existsByIdUsuario(user.getId_usuario())) {

                monitor_entidad nuevo = new monitor_entidad();
                nuevo.setIdUsuario(user.getId_usuario());
                nuevo.setNombre(user.getUsername());
                nuevo.setApellido("-");
                nuevo.setMaterias("-");
                nuevo.setDisponibilidad("-");
                nuevo.setEmail("-");
                nuevo.setTelefono("-");
                nuevo.setSemestre(0);
                nuevo.setCalificacion_promedio(0); 
                nuevo.setIdCarrera(1); 
                nuevo.setCarrera("Sin asignar");
                repoMon.save(nuevo);
            }
        }

        return repoMon.findAll();
    }

    public monitor_entidad obtenerMonitorPorId(int id) {
        return repoMon.findById(id).orElse(null);
    }

    public void guardarMonitor(monitor_entidad monitor) {
        repoMon.save(monitor);
    }

    public List<monitor_entidad> buscarPorMateriaONombre(String q) {

        // si la barra está vacía, devolver todos
        if (q == null || q.isBlank()) {
            return this.obtenerMonitores();
        }

        // buscar por nombre y por materias
        List<monitor_entidad> porNombre = repoMon.findByNombreContainingIgnoreCase(q);
        List<monitor_entidad> porMateria = repoMon.findByMateriasContainingIgnoreCase(q);

        // combinar sin duplicados usando LinkedHashMap
        Map<Integer, monitor_entidad> mapa = new LinkedHashMap<>();

        if (porNombre != null) {
            for (monitor_entidad m : porNombre) {
                mapa.put(m.getIdUsuario(), m);
            }
        }
        if (porMateria != null) {
            for (monitor_entidad m : porMateria) {
                mapa.put(m.getIdUsuario(), m);
            }
        }

        return new ArrayList<>(mapa.values());
    }

}
