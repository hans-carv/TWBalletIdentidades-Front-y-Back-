package com.qv.ballet_api.controller;

import com.qv.ballet_api.entity.Curso;
import com.qv.ballet_api.entity.Horario;
import com.qv.ballet_api.entity.Novedad;
import com.qv.ballet_api.repository.CursoRepository;
import com.qv.ballet_api.repository.NovedadRepository;
import com.qv.ballet_api.service.NovedadesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/contenido")
@Tag(name = "Novedades y Cursos")
public class NovedadesController {

    private final CursoRepository cursoRepository;
    private final NovedadRepository novedadRepository;

    @Autowired
    private NovedadesService novedadService;

    public NovedadesController(NovedadRepository novedadRepository, CursoRepository cursoRepository) {
        this.novedadRepository = novedadRepository;
        this.cursoRepository = cursoRepository;
    }

    @GetMapping("/novedades")
    @Operation(summary = "Ver todas las novedades (activas e inactivas)")
    public ResponseEntity<List<Novedad>> getNovedades() {
        return ResponseEntity.ok(novedadRepository.findAll());
    }

    @PostMapping("/admin/novedades")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Crear nueva novedad")
    public ResponseEntity<Novedad> crearNovedad(@Valid @RequestBody Novedad novedad) {
        novedad.setActivo(true);
        return ResponseEntity.ok(novedadRepository.save(novedad));
    }

    @PutMapping("/admin/novedades/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Editar novedad")
    public ResponseEntity<Novedad> editarNovedad(@PathVariable Long id, @RequestBody Novedad data) {
        Novedad novedadExistente = novedadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Novedad ID " + id + " no existe."));

        if (data.getTitle() != null) novedadExistente.setTitle(data.getTitle());
        if (data.getBody() != null) novedadExistente.setBody(data.getBody());
        if (data.getImage() != null) novedadExistente.setImage(data.getImage());

        return ResponseEntity.ok(novedadRepository.save(novedadExistente));
    }

    @DeleteMapping("/admin/novedades/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Borrar novedad")
    public ResponseEntity<?> borrarNovedad(@PathVariable Long id) {
        novedadService.cambiarEstadoNovedad(id, false);
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Novedad desactivada correctamente.");
        return ResponseEntity.ok(respuesta);
    }

    @PatchMapping("/admin/novedades/{id}/reactivar")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Reactivar novedad")
    public ResponseEntity<?> reactivarNovedad(@PathVariable Long id) {
        novedadService.cambiarEstadoNovedad(id, true);
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Novedad reactivada con éxito.");
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/cursos")
    @Operation(summary = "Ver cursos y sus horarios")
    public ResponseEntity<List<Curso>> getCursos() {
        return ResponseEntity.ok(cursoRepository.findAll());
    }

    @PostMapping("/admin/cursos")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Crear curso con horarios")
    public ResponseEntity<Curso> crearCurso(@Valid @RequestBody Curso curso) {
        if (curso.getHorarios() != null) {
            for (Horario horario : curso.getHorarios()) {
                horario.setCurso(curso);
            }
        }
        curso.setActivo(true);
        return ResponseEntity.ok(cursoRepository.save(curso));
    }

    @PutMapping("/admin/cursos/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Editar curso")
    public ResponseEntity<Curso> editarCurso(@PathVariable Long id, @RequestBody Curso data) {
        Curso cursoExistente = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso ID " + id + " no existe."));

        if (data.getIdentificador() != null) cursoExistente.setIdentificador(data.getIdentificador());
        if (data.getCategoria() != null) cursoExistente.setCategoria(data.getCategoria());
        if (data.getProfesor() != null) cursoExistente.setProfesor(data.getProfesor());
        if (data.getSala() != null) cursoExistente.setSala(data.getSala());
        if (data.getFoto() != null) cursoExistente.setFoto(data.getFoto());

        if (data.getHorarios() != null && !data.getHorarios().isEmpty()) {
            cursoExistente.getHorarios().clear();
            for (Horario horario : data.getHorarios()) {
                horario.setCurso(cursoExistente);
                cursoExistente.getHorarios().add(horario);
            }
        }

        return ResponseEntity.ok(cursoRepository.save(cursoExistente));
    }

    @DeleteMapping("/admin/cursos/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Borrar (desactivar) curso")
    public ResponseEntity<?> borrarCurso(@PathVariable Long id) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));
        curso.setActivo(false);
        cursoRepository.save(curso);
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Curso desactivado correctamente.");
        return ResponseEntity.ok(respuesta);
    }

    @PatchMapping("/admin/cursos/{id}/reactivar")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Reactivar curso")
    public ResponseEntity<?> reactivarCurso(@PathVariable Long id) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));
        curso.setActivo(true);
        cursoRepository.save(curso);
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Curso reactivado con éxito.");
        return ResponseEntity.ok(respuesta);
    }
}