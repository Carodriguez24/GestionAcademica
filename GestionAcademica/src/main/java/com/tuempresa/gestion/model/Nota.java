package com.tuempresa.gestion.model;

public class Nota {
    private int idNota;
    private int idEstudiante;
    private int idClase;
    private double nota;
    private String comentario;

    // Constructor vacío
    public Nota() {}

    // Constructor completo
    public Nota(int idNota, int idEstudiante, int idClase, double nota, String comentario) {
        this.idNota = idNota;
        this.idEstudiante = idEstudiante;
        this.idClase = idClase;
        this.nota = nota;
        this.comentario = comentario;
    }

    // Getters y Setters
    public int getIdNota() { return idNota; }
    public void setIdNota(int idNota) { this.idNota = idNota; }

    public int getIdEstudiante() { return idEstudiante; }
    public void setIdEstudiante(int idEstudiante) { this.idEstudiante = idEstudiante; }

    public int getIdClase() { return idClase; }
    public void setIdClase(int idClase) { this.idClase = idClase; }

    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }
}