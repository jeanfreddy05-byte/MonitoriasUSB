package com.example.demo.entidades;

import jakarta.persistence.*;

@Entity
@Table(name = "monitor")
public class monitor_entidad {

    @Id
    @Column(name = "id_usuario")
    private int idUsuario;

    @Column(length = 100)
    private String nombre;

    @Column(length = 100)
    private String apellido;

    @Column(name = "id_carrera")
    private Integer idCarrera; // FK a carrera.id_carrera

    @Column(length = 255)
    private String carrera; // Nombre visible

    private int semestre;

    @Column(length = 100)
    private String email;

    @Column(length = 15)
    private String telefono;

    @Column(length = 255)
    private String foto;

    private double calificacion_promedio;

    @Column(length = 255)
    private String disponibilidad;

    @Column(length = 255)
    private String materias;


    // ==========================
    // GETTERS & SETTERS
    // ==========================

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Integer getIdCarrera() {
        return idCarrera;
    }

    public void setIdCarrera(Integer idCarrera) {
        this.idCarrera = idCarrera;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public double getCalificacion_promedio() {
        return calificacion_promedio;
    }

    public void setCalificacion_promedio(double calificacion_promedio) {
        this.calificacion_promedio = calificacion_promedio;
    }

    public String getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(String disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public String getMaterias() {
        return materias;
    }

    public void setMaterias(String materias) {
        this.materias = materias;
    }
}
