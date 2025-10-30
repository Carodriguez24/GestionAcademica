package com.tuempresa.gestion.model;

public class ActividadExtraCurricular {
    private int idActividad;
    private String nombre;
    private String descripcion;
    private String fechaInicio;
    private String fechaFin;
    private int idEstudiante;
    private Integer idProfesor; // Integer para permitir null

    public ActividadExtraCurricular(int idActividad, String nombre, String descripcion,
                                    String fechaInicio, String fechaFin,
                                    int idEstudiante, Integer idProfesor) {
        this.idActividad = idActividad;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.idEstudiante = idEstudiante;
        this.idProfesor = idProfesor;
    }

    public ActividadExtraCurricular() {}

    // Getters y setters
    public int getIdActividad() { return idActividad; }
    public void setIdActividad(int idActividad) { this.idActividad = idActividad; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(String fechaInicio) { this.fechaInicio = fechaInicio; }

    public String getFechaFin() { return fechaFin; }
    public void setFechaFin(String fechaFin) { this.fechaFin = fechaFin; }

    public int getIdEstudiante() { return idEstudiante; }
    public void setIdEstudiante(int idEstudiante) { this.idEstudiante = idEstudiante; }

    public Integer getIdProfesor() { return idProfesor; }
    public void setIdProfesor(Integer idProfesor) { this.idProfesor = idProfesor; }

    @Override
    public String toString() {
        return idActividad + " - " + nombre + " (" + fechaInicio + " -> " + fechaFin + ")";
    }
}
