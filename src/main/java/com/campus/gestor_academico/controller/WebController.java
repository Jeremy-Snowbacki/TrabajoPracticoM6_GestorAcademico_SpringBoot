// 📌 Controlador para las vistas web (JSP)
package com.campus.gestor_academico.controller;

import com.campus.gestor_academico.model.Estudiante;
import com.campus.gestor_academico.model.Curso;
import com.campus.gestor_academico.service.EstudianteService;
import com.campus.gestor_academico.service.CursoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class WebController {

    private final EstudianteService estudianteService;
    private final CursoService cursoService;

    public WebController(EstudianteService estudianteService, CursoService cursoService) {
        this.estudianteService = estudianteService;
        this.cursoService = cursoService;
    }

    // 📍 Maneja GET /login y muestra login.jsp
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // 📍 Página de inicio - muestra lista de estudiantes y cursos
    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("estudiantes", estudianteService.listar());
        model.addAttribute("cursos", cursoService.listar());
        return "lista";
    }

    // 📍 Muestra formulario para añadir nuevo estudiante
    @GetMapping("/estudiantes/nuevo")
    public String nuevoEstudiante(Model model) {
        model.addAttribute("estudiante", new Estudiante());
        return "formulario";
    }

    // 📍 Procesa POST para guardar nuevo estudiante
    @PostMapping("/estudiantes/guardar")
    public String guardarEstudiante(@ModelAttribute Estudiante estudiante) {
        estudianteService.guardar(estudiante);
        return "redirect:/";
    }

    // 📍 Muestra formulario para añadir nuevo curso
    @GetMapping("/cursos/nuevo")
    public String nuevoCurso(Model model) {
        model.addAttribute("curso", new Curso());
        return "formulario-curso";
    }

    // 📍 Procesa POST para guardar nuevo curso
    @PostMapping("/cursos/guardar")
    public String guardarCurso(@ModelAttribute Curso curso) {
        cursoService.guardar(curso);
        return "redirect:/";
    }
}
