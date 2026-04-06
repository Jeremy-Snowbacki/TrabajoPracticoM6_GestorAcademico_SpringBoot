package com.campus.gestor_academico.service;

import com.campus.gestor_academico.model.Estudiante;
import com.campus.gestor_academico.repository.EstudianteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Define que esta clase es un servicio gestionado por Spring
public class EstudianteService {

    private final EstudianteRepository repo;

    public EstudianteService(EstudianteRepository repo) {
        this.repo = repo;
    }

    // Persistir estudiante
    public Estudiante guardar(Estudiante estudiante) {
        return repo.save(estudiante);
    }

    // Consultar todos los estudiantes
    public List<Estudiante> listar() {
        return repo.findAll();
    }

    // 📌 Eliminar entidad por ID
    public void eliminar(Long id) {
        repo.deleteById(id);
    }

}
