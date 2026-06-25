package com.qv.ballet_api.repository;
import com.qv.ballet_api.entity.Voucher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface VoucherRepository extends JpaRepository<Voucher, Long> {
    Optional<Voucher> findByCodigo(String codigo);

    Long countByIdObra(Long idObra);

    Long countByIdObraAndDisponibleFalse(Long idObra);

    @Query("SELECT COALESCE(SUM(v.cantidadAsientos), 0) FROM Voucher v WHERE v.idObra = :idObra AND v.disponible = true")
    Integer sumarAsientosPendientesPorObra(@Param("idObra") Long idObra);

    List<Voucher> findByIdObra(Long idObra);
}