package com.tuempresa.gestion.model;

public class ClaseAsignada {
    private int id;
    private int idEstudiante;
    private int idProfesor;
    private String nombreClase;
    private String horario;

    public ClaseAsignada() {}

    public ClaseAsignada(int id, int idEstudiante, int idProfesor, String nombreClase, String horario) {
        this.id = id;
        this.idEstudiante = idEstudiante;
        this.idProfesor = idProfesor;
        this.nombreClase = nombreClase;
        this.horario = horario;
    }

    // getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdEstudiante() { return idEstudiante; }
    public void setIdEstudiante(int idEstudiante) { this.idEstudiante = idEstudiante; }
    public int getIdProfesor() { return idProfesor; }
    public void setIdProfesor(int idProfesor) { this.idProfesor = idProfesor; }
    public String getNombreClase() { return nombreClase; }
    public void setNombreClase(String nombreClase) { this.nombreClase = nombreClase; }
    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }

    @Override
    public String toString() {
        return id + " - " + nombreClase + " | EstudianteID: " + idEstudiante + " | ProfesorID: " + idProfesor + " | " + horario;
    }
}
