package com.qv.ballet_api.controller;

import com.qv.ballet_api.dto.RespuestaReservaDTO;
import com.qv.ballet_api.entity.Asiento;
import com.qv.ballet_api.entity.Obra;
import com.qv.ballet_api.repository.AsientoRepository;
import com.qv.ballet_api.repository.ObraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RestController
@RequestMapping("/api/taquilla/internos")
public class InternosController {

    @Autowired private ObraRepository obraRepository;
    @Autowired private AsientoRepository asientoRepository;

    @PostMapping("/ocupar-asientos")
    @Transactional
    public RespuestaReservaDTO ocuparAsientos(
            @RequestParam("idObra") Long idObra,
            @RequestParam("asientosIds") List<String> asientosIds
    ) {
        System.out.println("DEBUG: Recibiendo solicitud para obra: " + idObra);
        System.out.println("DEBUG: Asientos a ocupar: " + asientosIds);

        Obra obra = obraRepository.findById(idObra)
                .orElseThrow(() -> new RuntimeException("Obra no encontrada"));

        StringBuilder textoSillas = new StringBuilder();

        for (String idOcupar : asientosIds) {
            try {
                String[] partes = idOcupar.split("_");
// Si recibes "Planta Baja_A1", partes[0] será "Planta Baja"

                String planta = partes[0].trim(); // 🔥 .trim() es vital para quitar espacios accidentales
                String fila = partes[1].replaceAll("[0-9]", "").trim();
                Integer numero = Integer.parseInt(partes[1].replaceAll("[^0-9]", ""));

                System.out.println("Buscando: Obra=" + idObra + ", Planta='" + planta + "', Fila='" + fila + "', Num=" + numero);

                Asiento silla = asientoRepository.findByObraIdAndPlantaAndFilaAndNumero(idObra, planta, fila, numero)
                        .orElseThrow(() -> new RuntimeException("Asiento no encontrado en DB"));

                if (silla.getOcupado()) {
                    throw new RuntimeException("Asiento ya ocupado");
                }

                silla.setOcupado(true);
                asientoRepository.save(silla);
                textoSillas.append(silla.getFila()).append(silla.getNumero()).append(" ");

            } catch (Exception e) {
                System.out.println("ERROR procesando asiento " + idOcupar + ": " + e.getMessage());
                throw e; // Esto hace que el micro de Canjes reciba el error
            }
        }

        RespuestaReservaDTO respuesta = new RespuestaReservaDTO();
        respuesta.setFechaEvento(obra.getFecha().toString());
        respuesta.setTextoSillas(textoSillas.toString().trim());

        return respuesta;
    }
}