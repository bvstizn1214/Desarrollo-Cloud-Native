package com.duoc.cursos_api.dto;

import com.duoc.cursos_api.model.DetalleInscripcion;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class InscripcionDetalleResponse {

    private Long id;
    private String nombreEstudiante;
    private LocalDate fecha;
    private Double total;
    private List<DetalleInscripcion> cursos;
}