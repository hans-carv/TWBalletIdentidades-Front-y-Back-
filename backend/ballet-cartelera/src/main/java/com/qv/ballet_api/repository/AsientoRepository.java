package com.qv.ballet_api.repository;

import com.qv.ballet_api.entity.Asiento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface AsientoRepository extends JpaRepository<Asiento, Long> {

    List<Asiento> findByObraId(Long obraId);

    Optional<Asiento> findByObraIdAndPlantaAndFilaAndNumero(Long obraId, String planta, String fila, Integer numero);

    Long countByObraId(Long obraId);
    Long countByObraIdAndOcupadoFalse(Long obraId);
}