package com.qv.ballet_api.controller;

import com.qv.ballet_api.dto.*;
import com.qv.ballet_api.entity.Compra;
import com.qv.ballet_api.entity.Voucher;
import com.qv.ballet_api.repository.CompraRepository;
import com.qv.ballet_api.repository.VoucherRepository;
import com.qv.ballet_api.service.CanjeService;
import com.qv.ballet_api.service.VoucherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/canjes")
@Tag(name = "Canjes", description = "Sistema de canje de códigos y auditoría de historial")
public class PagoController {

    private final CanjeService canjeService;
    private final VoucherService voucherService;
    private final CompraRepository compraRepository;
    private final VoucherRepository voucherRepository;

    public PagoController(CanjeService canjeService,
                          VoucherService voucherService,
                          CompraRepository compraRepository,
                          VoucherRepository voucherRepository) {
        this.canjeService = canjeService;
        this.voucherService = voucherService;
        this.compraRepository = compraRepository;
        this.voucherRepository = voucherRepository;
    }

    @PostMapping("/canjear")
    @Operation(summary = "Canjear código de asientos", description = "Procesa el canje de un voucher por asientos reales")
    public ResponseEntity<PagoResponse> canjearCodigo(@RequestBody CanjeRequest request) {
        PagoResponse resultado = canjeService.procesarCanje(request);
        if ("EXITO".equals(resultado.getEstado())) {
            return ResponseEntity.ok(resultado);
        } else {
            return ResponseEntity.badRequest().body(resultado);
        }
    }

    @GetMapping("/historial")
    @Operation(summary = "Ver mis compras", description = "Devuelve el historial de tickets del usuario logueado.")
    public ResponseEntity<List<HistorialResponse>> verMiHistorial() {
        String emailUsuario = SecurityContextHolder.getContext().getAuthentication().getName();
        List<Compra> comprasDelUsuario = compraRepository.findByUsuarioEmail(emailUsuario);
        List<HistorialResponse> historial = new ArrayList<>();

        for (Compra c : comprasDelUsuario) {
            HistorialResponse hr = new HistorialResponse();
            hr.setTicket(c.getCodigoTicket());
            hr.setIdObra(String.valueOf(c.getIdObra()));
            hr.setFechaEvento(c.getFechaEvento());
            hr.setCantidadAsientos(c.getCantidadAsientos());
            hr.setAsientosSeleccionados(c.getAsientosSeleccionados());

            historial.add(hr);
        }

        return ResponseEntity.ok(historial);
    }

    @PostMapping("/admin/generar")
    @Operation(summary = "Generar un nuevo Voucher (Admin)")
    public ResponseEntity<Voucher> generarVoucher(@Valid @RequestBody VoucherRequest request) {
        Voucher nuevoVoucher = voucherService.generarVoucher(request.getIdObra(), request.getCantidadAsientos());
        return ResponseEntity.ok(nuevoVoucher);
    }

    @GetMapping("/validar-voucher")
    @Operation(summary = "Validar voucher", description = "Verifica existencia, obra, disponibilidad y capacidad.")
    public ResponseEntity<?> validarVoucher(@RequestParam String codigo, @RequestParam Long idObra) {
        Voucher voucher = voucherService.buscarPorCodigo(codigo);

        if (voucher == null) {
            return ResponseEntity.badRequest().body(java.util.Map.of("mensaje", "El código no existe."));
        }

        if (!voucher.getIdObra().equals(idObra)) {
            return ResponseEntity.badRequest().body(java.util.Map.of("mensaje", "Este código no es válido para esta obra específica."));
        }

        if (!voucher.getDisponible()) {
            return ResponseEntity.badRequest().body(java.util.Map.of("mensaje", "Este código ya fue utilizado o no está disponible."));
        }

        return ResponseEntity.ok(java.util.Map.of(
                "valido", true,
                "cantidadAsientos", voucher.getCantidadAsientos()
        ));
    }


    @GetMapping("/admin/reportes/obra/{idObra}/usuarios")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Reporte de Usuarios y Asientos", description = "Muestra quién canjeó qué asientos para una obra específica.")
    public ResponseEntity<List<ReporteUsuariosDTO>> reporteUsuariosPorObra(@PathVariable Long idObra) {
        List<Compra> compras = compraRepository.findByIdObra(idObra);
        List<ReporteUsuariosDTO> reporte = new ArrayList<>();

        for (Compra c : compras) {
            ReporteUsuariosDTO dto = new ReporteUsuariosDTO();
            dto.setUsuarioEmail(c.getUsuarioEmail());
            try {
                String nombreExtraido = c.getUsuarioEmail().split("@")[0];
                nombreExtraido = nombreExtraido.substring(0, 1).toUpperCase() + nombreExtraido.substring(1);
                dto.setUsuarioNombre(nombreExtraido);
            } catch (Exception e) {
                dto.setUsuarioNombre("Usuario");
            }
            dto.setAsientosSeleccionados(c.getAsientosSeleccionados());
            dto.setCodigoTicket(c.getCodigoTicket());
            dto.setVoucherUsado(c.getCodigoCanjeUsado());
            dto.setFechaCompra(c.getFechaCompra());
            reporte.add(dto);
        }
        return ResponseEntity.ok(reporte);
    }

    @GetMapping("/admin/reportes/obra/{idObra}/estadisticas")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Estadísticas de Canjes", description = "Muestra asientos disponibles vs canjeados por obra.")
    public ResponseEntity<ReporteEstadisticasDTO> reporteEstadisticasPorObra(@PathVariable Long idObra) {
        ReporteEstadisticasDTO stats = new ReporteEstadisticasDTO();
        stats.setIdObra(idObra);

        stats.setAsientosYaCanjeados(compraRepository.sumarAsientosCanjeadosPorObra(idObra));
        stats.setAsientosPendientesCanje(voucherRepository.sumarAsientosPendientesPorObra(idObra));

        stats.setTotalVouchersEmitidos(voucherRepository.countByIdObra(idObra));
        stats.setVouchersYaCanjeados(voucherRepository.countByIdObraAndDisponibleFalse(idObra));

        return ResponseEntity.ok(stats);
    }


    @GetMapping("/admin/reportes/obra/{idObra}/vouchers")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Lista de Vouchers", description = "Muestra todos los vouchers generados para una obra.")
    public ResponseEntity<List<Voucher>> listadoVouchersPorObra(@PathVariable Long idObra) {
        return ResponseEntity.ok(voucherRepository.findByIdObra(idObra));
    }
}