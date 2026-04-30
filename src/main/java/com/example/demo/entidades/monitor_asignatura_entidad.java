package com.example.demo.entidades;

import jakarta.persistence.*;

@Entity
@Table(name = "monitor_asignatura")
public class monitor_asignatura_entidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_monitor_asignatura")
    private int idMonitorAsignatura;

    @Column(name = "id_usuario_monitor", nullable = false)
    private int idUsuarioMonitor;

    @Column(name = "id_asignatura", nullable = false)
    private int idAsignatura;

    // Getters y Setters
    public int getIdMonitorAsignatura() {
        return idMonitorAsignatura;
    }

    public void setIdMonitorAsignatura(int idMonitorAsignatura) {
        this.idMonitorAsignatura = idMonitorAsignatura;
    }

    public int getIdUsuarioMonitor() {
        return idUsuarioMonitor;
    }

    public void setIdUsuarioMonitor(int idUsuarioMonitor) {
        this.idUsuarioMonitor = idUsuarioMonitor;
    }

    public int getIdAsignatura() {
        return idAsignatura;
    }

    public void setIdAsignatura(int idAsignatura) {
        this.idAsignatura = idAsignatura;
    }
}

