package com.qv.ballet_api.client;

import com.qv.ballet_api.config.FeignClientConfig;
import com.qv.ballet_api.dto.RespuestaReservaDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "taquilla-service", url = "http://localhost:8082", configuration = FeignClientConfig.class)
public interface TaquillaClient {

    @PostMapping("/api/taquilla/internos/ocupar-asientos")
    RespuestaReservaDTO ocuparAsientosEnTaquilla(
            @RequestParam("idObra") Long idObra,
            @RequestParam("asientosIds") List<String> asientosIds
    );
}