package com.tuempresa.gestion.model;

public class Estudiante {
    private int id;
    private String nombre;
    private String apellido;
    private String correo;
    private String fechaNacimiento; // ISO string yyyy-MM-dd

    public Estudiante() {}

    public Estudiante(int id, String nombre, String apellido, String correo, String fechaNacimiento) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.fechaNacimiento = fechaNacimiento;
    }

    // getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    @Override
    public String toString() {
        return id + " - " + nombre + " " + apellido + " | " + correo + " | " + fechaNacimiento;
    }
}
