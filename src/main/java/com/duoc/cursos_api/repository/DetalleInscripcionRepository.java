package com.duoc.cursos_api.repository;

import com.duoc.cursos_api.model.DetalleInscripcion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DetalleInscripcionRepository
        extends JpaRepository<DetalleInscripcion, Long> {

    List<DetalleInscripcion> findByInscripcionId(Long inscripcionId);
}