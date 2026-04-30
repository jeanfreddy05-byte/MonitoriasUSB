package com.example.demo.entidades;

import jakarta.persistence.*;

@Entity
@Table(name = "asignatura")
public class asignatura_entidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_asignatura")
    private int idAsignatura;

    @Column(name = "id_area", nullable = false)
    private int idArea;

    @Column(name = "nombre_asignatura", length = 100, nullable = false)
    private String nombreAsignatura;

    @Column(nullable = false)
    private int creditos;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_asignatura", nullable = false)
    private TipoAsignatura tipoAsignatura;

    @Column(nullable = false)
    private int semestre;

    public enum TipoAsignatura {
        obligatoria, electiva
    }

    // Getters y Setters
    public int getIdAsignatura() {
        return idAsignatura;
    }

    public void setIdAsignatura(int idAsignatura) {
        this.idAsignatura = idAsignatura;
    }

    public int getIdArea() {
        return idArea;
    }

    public void setIdArea(int idArea) {
        this.idArea = idArea;
    }

    public String getNombreAsignatura() {
        return nombreAsignatura;
    }

    public void setNombreAsignatura(String nombreAsignatura) {
        this.nombreAsignatura = nombreAsignatura;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public TipoAsignatura getTipoAsignatura() {
        return tipoAsignatura;
    }

    public void setTipoAsignatura(TipoAsignatura tipoAsignatura) {
        this.tipoAsignatura = tipoAsignatura;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }
}

