package com.qv.ballet_api.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cursos")
@Data
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotBlank(message = "Error: El identificador del grupo es obligatorio (Ej. A, B, 1).")
    private String identificador;

    @NotBlank(message = "Error: La categoría es obligatoria (Ej. Infantil, Juvenil, Adultos).")
    private String categoria;

    @NotBlank(message = "Error: Debes asignar un profesor al curso.")
    private String profesor;

    @NotBlank(message = "Error: La sala es obligatoria.")
    private String sala;

    @NotBlank(message = "Error: La ruta de la foto es obligatoria.")
    private String foto;

    @NotEmpty(message = "Error: El curso debe tener al menos un horario asignado.")
    @Valid
    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Horario> horarios = new ArrayList<>();

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private boolean activo = true;
}