package com.example.demo.entidades;

import jakarta.persistence.*;

@Entity
@Table(name = "area")
public class area_entidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_area")
    private int idArea;

    @Column(name = "id_carrera", nullable = false)
    private int idCarrera;

    @Column(name = "nombre_area", length = 100, nullable = false)
    private String nombreArea;

    // Getters y Setters
    public int getIdArea() {
        return idArea;
    }

    public void setIdArea(int idArea) {
        this.idArea = idArea;
    }

    public int getIdCarrera() {
        return idCarrera;
    }

    public void setIdCarrera(int idCarrera) {
        this.idCarrera = idCarrera;
    }

    public String getNombreArea() {
        return nombreArea;
    }

    public void setNombreArea(String nombreArea) {
        this.nombreArea = nombreArea;
    }
}

