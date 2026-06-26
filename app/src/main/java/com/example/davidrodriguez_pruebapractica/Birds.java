package com.example.davidrodriguez_pruebapractica;

public class Birds {
    private String nombre;
    private String color;
    private String poder;
    private String descripcion;

    public Birds(String nombre, String color) {
        this.nombre = nombre;
        this.color = color;
    }

    public Birds(String nombre, String color, String poder, String descripcion) {
        this.nombre = nombre;
        this.color = color;
        this.poder = poder;
        this.descripcion = descripcion;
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
