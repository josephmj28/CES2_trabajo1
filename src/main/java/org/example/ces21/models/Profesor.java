package org.example.ces21.models;

import java.util.List;

public class Profesor {

    private String nombre;
    private int edad;
    private String especialidad;
    private double salario;
    private List<Curso> cursos;  // Relación uno a muchos con Curso

    public Profesor(String nombre, int edad, String especialidad, double salario, List<Curso> cursos) {
        this.nombre = nombre;
        this.edad = edad;
        this.especialidad = especialidad;
        this.salario = salario;
        this.cursos = cursos;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }

    public List<Curso> getCursos() { return cursos; }
    public void setCursos(List<Curso> cursos) { this.cursos = cursos; }
}


