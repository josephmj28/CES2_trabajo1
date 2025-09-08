package org.example.ces21.controllers;

import org.example.ces21.models.Curso;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.example.ces21.repositories.ProfesorRepository;

import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Controller
public class ProfesorController {

    @GetMapping("peticion1")
    public String peticion1(Model model) {

        String salida = ProfesorRepository.lista.stream()
                .map(profesor -> profesor.getNombre())
                .collect(Collectors.joining(", "));

        model.addAttribute("resultado", salida);
        return "vista1";
    }




    @GetMapping("peticion2")
    public String peticion2(Model model) {

        DoubleSummaryStatistics estadisticas = ProfesorRepository.lista.stream()
                .collect(Collectors.summarizingDouble(profesor -> profesor.getCursos().size()));

        model.addAttribute("conteo", estadisticas.getCount());     // cantidad de profesores
        model.addAttribute("sumatotal", estadisticas.getSum());    // cantidad total de cursos
        model.addAttribute("promedio", estadisticas.getAverage()); // promedio de cursos por profesor
        model.addAttribute("min", estadisticas.getMin());          // profesor con menos cursos
        model.addAttribute("max", estadisticas.getMax());          // profesor con más cursos

        return "vista2";


    }



    @GetMapping("peticion3")
    public String peticion3(Model model) {

        List<Curso> cursos = ProfesorRepository.lista.stream()
                .flatMap(profesor -> profesor.getCursos().stream())
                .toList();

        List<String> nombresCursos = cursos.stream()
                .map(Curso::getNombre)
                .toList();

        model.addAttribute("cursos", cursos);
        model.addAttribute("nombreCursos", nombresCursos);

        return "vista3";

    }

    @GetMapping("peticion4")
    public String peticion4(Model model) {


            // Consulta 1: ¿Hay profesores que no tienen cursos?
        Boolean sinCursos = ProfesorRepository.lista.stream()
                .anyMatch(profesor -> profesor.getCursos().isEmpty());

            // Consulta 2: ¿Hay profesores que tienen más de un curso?
        Boolean masDeUnCurso = ProfesorRepository.lista.stream()
                .anyMatch(profesor -> profesor.getCursos().size() > 1);

            // Consulta 3: ¿Ningún profesor tiene 3 o más cursos?
        Boolean ningunoMasDeTres = ProfesorRepository.lista.stream()
                .noneMatch(profesor -> profesor.getCursos().size() >= 3);

        model.addAttribute("sinCursos", sinCursos);
        model.addAttribute("masDeUnCurso", masDeUnCurso);
        model.addAttribute("ningunoMasDeTres", ningunoMasDeTres);

        return "vista4";
    }








    @GetMapping("peticion5")
    public String peticion5x    (Model model) {

        List<Curso> cursos = ProfesorRepository.lista.stream()
                .flatMap(profesor -> profesor.getCursos().stream())
                .toList();

        Optional<Curso> cursoMasLargo = cursos.stream()
                .max(Comparator.comparing(Curso::getDuracionHoras));

        cursoMasLargo.ifPresent(curso -> model.addAttribute("cursoMasLargo", curso));

        return "vista5";

    }
}




