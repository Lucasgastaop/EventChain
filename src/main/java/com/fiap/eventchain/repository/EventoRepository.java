package com.fiap.eventchain.repository;

import com.fiap.eventchain.entity.Evento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface EventoRepository extends JpaRepository<Evento, Long> {

    /** Projeção usada nas consultas de resumo (Spring Data — interface com getters compatíveis com o SELECT). */
    interface EventoResumoProjection {
        String getNome();

        LocalDateTime getData();
    }

    Page<Evento> findByDataBetween(LocalDateTime inicio, LocalDateTime fim, Pageable pageable);

    Page<Evento> findByLocalContainingIgnoreCase(String trechoLocal, Pageable pageable);

    Page<Evento> findByNomeContainingIgnoreCase(String trechoNome, Pageable pageable);

    @Query("select e.nome as nome, e.data as data from Evento e")
    Page<EventoResumoProjection> findAllResumo(Pageable pageable);

    @Query("select e.nome as nome, e.data as data from Evento e where lower(e.nome) like lower(concat('%', :trecho, '%'))")
    Page<EventoResumoProjection> findResumoByNomeContaining(@Param("trecho") String trecho, Pageable pageable);
}
