package com.example.davidrodriguez_pruebapractica;

import java.io.Serializable;

public class Birds implements Serializable {
    private int imagen;
    private String nombre;
    private String color;
    private String poder;
    private String descripcion;

    public Birds(int imagen, String nombre, String color) {
        this.imagen = imagen;
        this.nombre = nombre;
        this.color = color;
    }

    public Birds(int imagen, String nombre, String color, String poder, String descripcion) {
        this.imagen = imagen;
        this.nombre = nombre;
        this.color = color;
        this.poder = poder;
        this.descripcion = descripcion;
    }

    public int getImagen() {
        return imagen;
    }

    public void setImagen(int imagen) {
        this.imagen = imagen;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getPoder() {
        return poder;
    }

    public void setPoder(String poder) {
        this.poder = poder;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
