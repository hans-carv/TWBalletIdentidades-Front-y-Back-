package com.qv.ballet_api.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "compras")
@Data
public class Compra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String codigoTicket;

    @Column(nullable = false)
    private Long idObra;

    private Integer cantidadAsientos;

    private String fechaEvento;

    @Column(unique = true)
    private String codigoCanjeUsado;

    private LocalDateTime fechaCompra = LocalDateTime.now();

    @Column(name = "usuario_email", nullable = false)
    private String usuarioEmail;

    private String asientosSeleccionados;
}