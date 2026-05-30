package com.duoc.cursos_api.dto;

import lombok.Data;

import java.util.List;

@Data
public class InscripcionRequest {

    private String nombreEstudiante;

    private List<Long> cursos;
}