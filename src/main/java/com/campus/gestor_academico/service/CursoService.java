package com.campus.gestor_academico.service;

import com.campus.gestor_academico.model.Curso;
import com.campus.gestor_academico.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Define que esta clase es un servicio gestionado por Spring
public class CursoService {

    private final CursoRepository repo;

    public CursoService(CursoRepository repo) {
        this.repo = repo;
    }

    // Persistir curso
    public Curso guardar(Curso curso) {
        return repo.save(curso);
    }

    // Consultar todos los cursos
    public List<Curso> listar() {
        return repo.findAll();
    }

    // 📌 Eliminar entidad por ID
    public void eliminar(Long id) {
        repo.deleteById(id);
    }

}
