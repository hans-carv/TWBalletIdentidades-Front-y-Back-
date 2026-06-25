package com.qv.ballet_api.dto;

import java.time.LocalDateTime;

public class ReporteUsuariosDTO {

    private String usuarioEmail;
    private String usuarioNombre;

    private String asientosSeleccionados;
    private String codigoTicket;
    private String voucherUsado;
    private LocalDateTime fechaCompra;

    public String getUsuarioEmail() { return usuarioEmail; }
    public void setUsuarioEmail(String usuarioEmail) { this.usuarioEmail = usuarioEmail; }

    public String getUsuarioNombre() { return usuarioNombre; }
    public void setUsuarioNombre(String usuarioNombre) { this.usuarioNombre = usuarioNombre; }

    public String getAsientosSeleccionados() { return asientosSeleccionados; }
    public void setAsientosSeleccionados(String asientosSeleccionados) { this.asientosSeleccionados = asientosSeleccionados; }

    public String getCodigoTicket() { return codigoTicket; }
    public void setCodigoTicket(String codigoTicket) { this.codigoTicket = codigoTicket; }

    public String getVoucherUsado() { return voucherUsado; }
    public void setVoucherUsado(String voucherUsado) { this.voucherUsado = voucherUsado; }

    public LocalDateTime getFechaCompra() { return fechaCompra; }
    public void setFechaCompra(LocalDateTime fechaCompra) { this.fechaCompra = fechaCompra; }
}