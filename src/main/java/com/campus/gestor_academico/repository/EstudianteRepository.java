package com.campus.gestor_academico.repository;

import com.campus.gestor_academico.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Marca esta interfaz como componente de acceso a datos
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    // JpaRepository proporciona métodos CRUD básicos, no es necesario definirlos aquí
}
