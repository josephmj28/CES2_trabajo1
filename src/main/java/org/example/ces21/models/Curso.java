package org.example.ces21.models;

public class Curso {

    private String nombre;
    private int duracionHoras;
    private String aula;

    public Curso(String nombre, int duracionHoras, String aula) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
        this.aula = aula;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getDuracionHoras() { return duracionHoras; }
    public void setDuracionHoras(int duracionHoras) { this.duracionHoras = duracionHoras; }

    public String getAula() { return aula; }
    public void setAula(String aula) { this.aula = aula; }
}


