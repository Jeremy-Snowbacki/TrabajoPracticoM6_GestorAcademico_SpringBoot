// 📌 Implementación del patrón MVC: Entidad Curso (Modelo)
package com.campus.gestor_academico.model;

import jakarta.persistence.*;

@Entity //  Define que esta clase es una entidad JPA
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    private String nombre;
    private String descripcion;

    //  Getters y setters para acceder y modificar los datos
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
