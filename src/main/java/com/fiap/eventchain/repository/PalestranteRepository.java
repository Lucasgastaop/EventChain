package com.fiap.eventchain.repository;

import com.fiap.eventchain.entity.Palestrante;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PalestranteRepository extends JpaRepository<Palestrante, Long> {

    Page<Palestrante> findByEspecialidadeContainingIgnoreCase(String trechoEspecialidade, Pageable pageable);

    Page<Palestrante> findByNomeContainingIgnoreCase(String trechoNome, Pageable pageable);

    @Query("select distinct p from Palestrante p join p.eventos e where e.id = :eventoId")
    Page<Palestrante> findByEventoId(@Param("eventoId") Long eventoId, Pageable pageable);
}
