package com.duoc.cursos_api.controller;

import com.duoc.cursos_api.dto.InscripcionDetalleResponse;
import com.duoc.cursos_api.dto.InscripcionRequest;
import com.duoc.cursos_api.model.Inscripcion;
import com.duoc.cursos_api.service.InscripcionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.duoc.cursos_api.dto.InscripcionDetalleResponse;

@RestController
@RequestMapping("/api/inscripciones")
public class InscripcionController {

    private final InscripcionService inscripcionService;

    public InscripcionController(
            InscripcionService inscripcionService) {

        this.inscripcionService = inscripcionService;
    }

    @PostMapping
    public Inscripcion registrar(
            @RequestBody InscripcionRequest request) {

        return inscripcionService.registrar(request);
    }

    @GetMapping
public List<Inscripcion> listar() {
    return inscripcionService.listarInscripciones();
}

@GetMapping("/{id}")
public InscripcionDetalleResponse obtenerPorId(
        @PathVariable Long id) {

    return inscripcionService.obtenerPorId(id);
}
}