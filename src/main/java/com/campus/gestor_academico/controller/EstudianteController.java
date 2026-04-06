// 📌 Controlador REST para Estudiante
package com.campus.gestor_academico.controller;

import com.campus.gestor_academico.model.Estudiante;
import com.campus.gestor_academico.service.EstudianteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private EstudianteService service;

    public EstudianteController(EstudianteService service) {
        this.service = service;
    }

    // 📍 Obtener todos los estudiantes
    @GetMapping
    public List<Estudiante> listar() {
        return service.listar();
    }

    // 📍 Crear nuevo estudiante
    @PostMapping
    public Estudiante guardar(@RequestBody Estudiante estudiante) {
        return service.guardar(estudiante);
    }

    // 📍 Actualizar estudiante
    @PutMapping("/{id}")
    public Estudiante actualizar(@PathVariable Long id, @RequestBody Estudiante estudiante) {
        estudiante.setId(id);
        return service.guardar(estudiante);
    }

    // 📍 Eliminar estudiante
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
