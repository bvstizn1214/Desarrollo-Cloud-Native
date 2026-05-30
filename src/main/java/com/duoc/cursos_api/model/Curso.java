package com.duoc.cursos_api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "CURSOS")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String instructor;
    private String duracion;
    private Double costo;

    public Curso() {
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getInstructor() {
        return instructor;
    }

    public String getDuracion() {
        return duracion;
    }

    public Double getCosto() {
        return costo;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    public void setCosto(Double costo) {
        this.costo = costo;
    }
}