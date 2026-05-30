package com.duoc.cursos_api.repository;

import com.duoc.cursos_api.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}