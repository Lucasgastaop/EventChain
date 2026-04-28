package com.fiap.eventchain.repository;

import com.fiap.eventchain.entity.Participante;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ParticipanteRepository extends JpaRepository<Participante, Long> {

    Page<Participante> findByNomeContainingIgnoreCase(String trechoNome, Pageable pageable);

    Page<Participante> findByEmailContainingIgnoreCase(String trechoEmail, Pageable pageable);

    @Query("select distinct p from Participante p join p.eventos e where e.id = :eventoId")
    Page<Participante> findByEventoId(@Param("eventoId") Long eventoId, Pageable pageable);
}
