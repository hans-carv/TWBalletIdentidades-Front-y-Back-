package com.qv.ballet_api.controller;

import com.qv.ballet_api.entity.Asiento;
import com.qv.ballet_api.entity.Obra;
import com.qv.ballet_api.repository.AsientoRepository;
import com.qv.ballet_api.repository.ObraRepository;
import com.qv.ballet_api.service.EventosService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/taquilla/cartelera")
@Tag(name = "Cartelera y Obras")
public class CarteleraController {

    private final ObraRepository obraRepository;

    @Autowired
    private EventosService eventosService;

    public CarteleraController(ObraRepository obraRepository) {
        this.obraRepository = obraRepository;
    }

    @GetMapping
    @Operation(summary = "Ver cartelera (Paginado)")
    public ResponseEntity<Page<Obra>> getCartelera(
            @Parameter(hidden = true)
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(obraRepository.findAll(pageable));
    }

    @PostMapping("/admin")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Crear nueva obra y generar sus asientos")
    public ResponseEntity<Obra> crearObra(@Valid @RequestBody Obra obra, @RequestParam Long idTeatro) {
        return ResponseEntity.ok(eventosService.crearObraManualmente(obra, idTeatro));
    }

    @PutMapping("/admin/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Editar obra (Actualización parcial)")
    public ResponseEntity<Obra> editarObra(@PathVariable Long id, @RequestBody Obra data) {
        Obra obra = obraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Obra ID " + id + " no existe"));

        if (data.getTitulo() != null) obra.setTitulo(data.getTitulo());
        if (data.getTeatro() != null) obra.setTeatro(data.getTeatro());
        if (data.getFecha() != null) obra.setFecha(data.getFecha());
        if (data.getImage() != null) obra.setImage(data.getImage());

        return ResponseEntity.ok(obraRepository.save(obra));
    }

    @DeleteMapping("/admin/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Borrado lógico de obra")
    public ResponseEntity<?> borrarObra(@PathVariable Long id) {
        eventosService.cambiarEstadoObra(id, false);
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Obra desactivada correctamente.");
        return ResponseEntity.ok(respuesta);
    }

    @PatchMapping("/admin/{id}/reactivar")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Reactivar obra")
    public ResponseEntity<?> reactivarObra(@PathVariable Long id) {
        eventosService.cambiarEstadoObra(id, true);
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Obra reactivada con éxito.");
        return ResponseEntity.ok(respuesta);
    }

    @Autowired
    private AsientoRepository asientoRepository;

    @GetMapping("/{idObra}/asientos")
    @Operation(summary = "Obtener estructura de asientos de una obra")
    public ResponseEntity<List<Asiento>> obtenerAsientosDeObra(@PathVariable Long idObra) {
        List<Asiento> asientos = asientoRepository.findByObraId(idObra);
        return ResponseEntity.ok(asientos);
    }

    @GetMapping("/obras/{idObra}/capacidad")
    public ResponseEntity<java.util.Map<String, Long>> obtenerCapacidadTeatro(@PathVariable Long idObra) {
        Long asientosTotales = asientoRepository.countByObraId(idObra);
        Long asientosLibres = asientoRepository.countByObraIdAndOcupadoFalse(idObra);

        return ResponseEntity.ok(java.util.Map.of(
                "totales", asientosTotales,
                "libres", asientosLibres
        ));
    }

}