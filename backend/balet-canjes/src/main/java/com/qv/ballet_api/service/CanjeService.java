package com.qv.ballet_api.service;

import com.qv.ballet_api.client.TaquillaClient;
import com.qv.ballet_api.dto.CanjeRequest;
import com.qv.ballet_api.dto.PagoResponse;
import com.qv.ballet_api.dto.RespuestaReservaDTO;
import com.qv.ballet_api.entity.Compra;
import com.qv.ballet_api.entity.Voucher;
import com.qv.ballet_api.repository.CompraRepository;
import com.qv.ballet_api.repository.VoucherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CanjeService {

    @Autowired private CompraRepository compraRepository;
    @Autowired private VoucherRepository voucherRepository;
    @Autowired private TaquillaClient taquillaClient;

    @Transactional
    public PagoResponse procesarCanje(CanjeRequest request) {

        if (request.getCodigoCanje() == null || request.getAsientosIds() == null || request.getAsientosIds().isEmpty()) {
            return new PagoResponse("ERROR", "Faltan datos o no seleccionaste asientos.");
        }

        String emailUsuario = SecurityContextHolder.getContext().getAuthentication().getName();
        String codigoDigitado = request.getCodigoCanje().toUpperCase();

        Voucher voucherValido = voucherRepository.findByCodigo(codigoDigitado).orElse(null);
        if (voucherValido == null) return new PagoResponse("ERROR", "Código inválido.");
        if (!voucherValido.getDisponible()) return new PagoResponse("ERROR", "Este código ya fue utilizado.");

        if (request.getAsientosIds().size() != voucherValido.getCantidadAsientos()) {
            return new PagoResponse("ERROR", "El voucher es para " + voucherValido.getCantidadAsientos() + " asientos.");
        }

        // 🔥 LLAMAMOS AL MICROSERVICIO B
        RespuestaReservaDTO datosDesdeTaquilla;
        try {
            datosDesdeTaquilla = taquillaClient.ocuparAsientosEnTaquilla(voucherValido.getIdObra(), request.getAsientosIds());
        } catch (Exception e) {
            return new PagoResponse("ERROR", "No se pudieron reservar los asientos en Taquilla. Es posible que ya estén ocupados.");
        }

        String ticketFinal = "TICKET-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        Compra nuevaCompra = new Compra();
        nuevaCompra.setCodigoTicket(ticketFinal);
        nuevaCompra.setIdObra(voucherValido.getIdObra());
        nuevaCompra.setFechaEvento(datosDesdeTaquilla.getFechaEvento());
        nuevaCompra.setAsientosSeleccionados(datosDesdeTaquilla.getTextoSillas());
        nuevaCompra.setCantidadAsientos(voucherValido.getCantidadAsientos());
        nuevaCompra.setCodigoCanjeUsado(codigoDigitado);
        nuevaCompra.setUsuarioEmail(emailUsuario);

        compraRepository.save(nuevaCompra);
        voucherValido.setDisponible(false);
        voucherRepository.save(voucherValido);

        return new PagoResponse("EXITO", "Compra realizada con éxito. Ticket: " + ticketFinal);
    }
}