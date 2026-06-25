package com.qv.ballet_api.dto;

import lombok.Data;

@Data
public class ReporteEstadisticasDTO {
    private Long idObra;
    private Integer asientosYaCanjeados;
    private Integer asientosPendientesCanje;
    private Long totalVouchersEmitidos;
    private Long vouchersYaCanjeados;
}