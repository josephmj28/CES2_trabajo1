package org.example.ces21.repositories;

import org.example.ces21.models.Curso;
import org.example.ces21.models.Profesor;


import java.util.Arrays;
import java.util.List;

public class ProfesorRepository {

    public final static List<Profesor> lista = Arrays.asList(
            new Profesor("Ana López", 40, "Matemáticas", 3500,
                    Arrays.asList(
                            new Curso("Álgebra", 60, "Aula 101"),
                            new Curso("Cálculo", 80, "Aula 102")
                        )
                ),
            new Profesor("Carlos Pérez", 35, "Historia", 3000,
                    Arrays.asList(new Curso("Historia Universal", 50, "Aula 201")
                        )
                ),
            new Profesor("Lucía Gómez", 29, "Inglés", 2800,
                    Arrays.asList(new Curso("Inglés Básico", 40, "Aula 301"),
                            new Curso("Inglés Avanzado", 60, "Aula 302")
                        )
                ),
            new Profesor("Juan Torres", 50, "Física", 4000,
                        List.of() // profesor sin cursos
                ),
            new Profesor("María Ramírez", 45, "Química", 3700,
                        Arrays.asList(new Curso("Química Orgánica", 70, "Aula 401")
                        )
                ),
            new Profesor("Sofía Hernández", 33, "Biología", 3100,
                        Arrays.asList(new Curso("Genética", 65, "Aula 402"),
                                new Curso("Botánica", 55, "Aula 403")
                        )
                ),
            new Profesor("Pedro Sánchez", 38, "Literatura", 3200,
                        Arrays.asList(new Curso("Literatura Española", 40, "Aula 501")
                        )
                ),
            new Profesor("Javier Ríos", 42, "Educación Física", 2900,
                        List.of() // sin cursos aún
                ),
            new Profesor("Laura Castillo", 31, "Arte", 3050,
                        Arrays.asList(new Curso("Pintura", 45, "Aula 601"),
                                new Curso("Escultura", 50, "Aula 602")
                        )
                ),
            new Profesor("Miguel Herrera", 47, "Informática", 3800,
                        Arrays.asList(new Curso("Programación en Java", 80, "Lab 701"),
                                new Curso("Bases de Datos", 70, "Lab 702")
                        )
                ),
            new Profesor("Camila Vélez", 29, "Filosofía", 2700,
                        List.of()
                ),
            new Profesor("Daniel Ortiz", 34, "Geografía", 3000,
                        Arrays.asList(new Curso("Geografía Humana", 55, "Aula 801")
                        )
                ),
            new Profesor("Felipe Suárez", 41, "Economía", 3600,
                        Arrays.asList(new Curso("Microeconomía", 60, "Aula 901"),
                                new Curso("Macroeconomía", 75, "Aula 902")
                        )
                ),
            new Profesor("Patricia Cárdenas", 37, "Psicología", 3300,
                        Arrays.asList(new Curso("Psicología General", 50, "Aula 1001")
                        )
                ),
            new Profesor("Esteban Vargas", 52, "Derecho", 4200,
                        Arrays.asList(new Curso("Derecho Penal", 90, "Aula 1101"),
                                new Curso("Derecho Civil", 80, "Aula 1102")
                        )
                ),
            new Profesor("Natalia Gómez", 28, "Música", 2900,
                        List.of()
                ),
            new Profesor("Andrés Correa", 39, "Arquitectura", 3500,
                        Arrays.asList(new Curso("Diseño Arquitectónico", 70, "Aula 1201")
                        )
                ),
            new Profesor("Paula Ruiz", 43, "Medicina", 4500,
                        Arrays.asList(new Curso("Anatomía", 100, "Lab 1301"),
                                new Curso("Fisiología", 90, "Lab 1302")
                        )
                ),
            new Profesor("Ricardo López", 36, "Sociología", 3100,
                    Arrays.asList(new Curso("Sociología Urbana", 60, "Aula 1401")
                        )
                ),
            new Profesor("Carolina Méndez", 40, "Ingeniería Civil", 4000,
                    Arrays.asList(new Curso("Estructuras", 80, "Aula 1501"),
                            new Curso("Hidráulica", 70, "Aula 1502")
                        )
                )
        );
    }



