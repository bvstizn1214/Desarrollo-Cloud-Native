package com.duoc.cursos_api.service;

import com.duoc.cursos_api.dto.InscripcionDetalleResponse;
import com.duoc.cursos_api.dto.InscripcionRequest;
import com.duoc.cursos_api.model.Curso;
import com.duoc.cursos_api.model.DetalleInscripcion;
import com.duoc.cursos_api.model.Inscripcion;
import com.duoc.cursos_api.repository.CursoRepository;
import com.duoc.cursos_api.repository.DetalleInscripcionRepository;
import com.duoc.cursos_api.repository.InscripcionRepository;
import org.springframework.stereotype.Service;
import com.duoc.cursos_api.dto.InscripcionDetalleResponse;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class InscripcionService {

    private final InscripcionRepository inscripcionRepository;
    private final DetalleInscripcionRepository detalleRepository;
    private final CursoRepository cursoRepository;

    public InscripcionService(
            InscripcionRepository inscripcionRepository,
            DetalleInscripcionRepository detalleRepository,
            CursoRepository cursoRepository) {

        this.inscripcionRepository = inscripcionRepository;
        this.detalleRepository = detalleRepository;
        this.cursoRepository = cursoRepository;
    }

    public Inscripcion registrar(InscripcionRequest request) {

        double total = 0;

        List<Curso> cursosSeleccionados = new ArrayList<>();

        for(Long idCurso : request.getCursos()) {

            Curso curso = cursoRepository.findById(idCurso)
                    .orElseThrow(() ->
                            new RuntimeException("Curso no encontrado"));

            cursosSeleccionados.add(curso);

            total += curso.getCosto();
        }

        Inscripcion inscripcion = Inscripcion.builder()
                .nombreEstudiante(request.getNombreEstudiante())
                .fecha(LocalDate.now())
                .total(total)
                .build();

        inscripcion = inscripcionRepository.save(inscripcion);

        for(Curso curso : cursosSeleccionados) {

            DetalleInscripcion detalle = new DetalleInscripcion();

detalle.setInscripcionId(inscripcion.getId());
detalle.setCursoId(curso.getId());
detalle.setNombreCurso(curso.getNombre());
detalle.setCosto(curso.getCosto());

            detalleRepository.save(detalle);
        }

        return inscripcion;
    }

    public List<Inscripcion> listarInscripciones() {
    return inscripcionRepository.findAll();
}

public InscripcionDetalleResponse obtenerPorId(Long id) {

    Inscripcion inscripcion = inscripcionRepository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Inscripción no encontrada"));

    List<DetalleInscripcion> detalles =
            detalleRepository.findByInscripcionId(id);

    InscripcionDetalleResponse response =
            new InscripcionDetalleResponse();

    response.setId(inscripcion.getId());
    response.setNombreEstudiante(
            inscripcion.getNombreEstudiante());
    response.setFecha(inscripcion.getFecha());
    response.setTotal(inscripcion.getTotal());
    response.setCursos(detalles);

    return response;
}
}