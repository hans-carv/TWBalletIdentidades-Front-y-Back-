package com.qv.ballet_api.repository;

import com.qv.ballet_api.entity.Obra;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ObraRepository extends JpaRepository<Obra, Long> {

    @EntityGraph(attributePaths = {"teatro"})
    Page<Obra> findAll(Pageable pageable);

    @EntityGraph(attributePaths = {"teatro"})
    Page<Obra> findAllByActivoTrue(Pageable pageable);

    @EntityGraph(attributePaths = {"teatro"})
    List<Obra> findAllByActivoTrue();

    boolean existsByTitulo(String titulo);
}