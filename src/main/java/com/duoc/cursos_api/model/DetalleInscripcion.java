package com.duoc.cursos_api.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "DETALLE_INSCRIPCION")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetalleInscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long inscripcionId;

    private Long cursoId;

    private String nombreCurso;

    private Double costo;
}