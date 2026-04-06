// 📌 Controlador REST para Curso
package com.campus.gestor_academico.controller;

import com.campus.gestor_academico.model.Curso;
import com.campus.gestor_academico.service.CursoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final CursoService service;

    public CursoController(CursoService service) {
        this.service = service;
    }

    // 📍 Obtener todos los cursos
    @GetMapping
    public List<Curso> listar() {
        return service.listar();
    }

    // 📍 Crear nuevo curso
    @PostMapping
    public Curso guardar(@RequestBody Curso curso) {
        return service.guardar(curso);
    }

    // 📍 Actualizar curso
    @PutMapping("/{id}")
    public Curso actualizar(@PathVariable Long id, @RequestBody Curso curso) {
        curso.setId(id);
        return service.guardar(curso);
    }

    // 📍 Eliminar curso
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
