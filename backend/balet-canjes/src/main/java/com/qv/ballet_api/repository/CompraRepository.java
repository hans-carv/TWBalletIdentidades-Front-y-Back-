package com.qv.ballet_api.repository;

import com.qv.ballet_api.entity.Compra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CompraRepository extends JpaRepository<Compra, Long> {

    List<Compra> findByUsuarioEmail(String usuarioEmail);

    boolean existsByCodigoCanjeUsado(String codigoCanjeUsado);

    List<Compra> findByIdObra(Long idObra);

    @Query("SELECT COALESCE(SUM(c.cantidadAsientos), 0) FROM Compra c WHERE c.idObra = :idObra")
    Integer sumarAsientosCanjeadosPorObra(@Param("idObra") Long idObra);
}