package com.duoc.cursos_api.repository;

import com.duoc.cursos_api.model.Inscripcion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InscripcionRepository
        extends JpaRepository<Inscripcion, Long> {
}