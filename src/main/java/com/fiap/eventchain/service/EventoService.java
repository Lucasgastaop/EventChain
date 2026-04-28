package com.fiap.eventchain.service;

import com.fiap.eventchain.config.ResourceNotFoundException;
import com.fiap.eventchain.dto.EventoRequestDto;
import com.fiap.eventchain.dto.EventoResponseDto;
import com.fiap.eventchain.dto.EventoResumoResponse;
import com.fiap.eventchain.dto.PageDto;
import com.fiap.eventchain.entity.Evento;
import com.fiap.eventchain.entity.Palestrante;
import com.fiap.eventchain.entity.Participante;
import com.fiap.eventchain.repository.EventoRepository;
import com.fiap.eventchain.repository.EventoRepository.EventoResumoProjection;
import com.fiap.eventchain.repository.PalestranteRepository;
import com.fiap.eventchain.repository.ParticipanteRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class EventoService {

    private final EventoRepository eventoRepository;
    private final ParticipanteRepository participanteRepository;
    private final PalestranteRepository palestranteRepository;

    public EventoService(EventoRepository eventoRepository,
                         ParticipanteRepository participanteRepository,
                         PalestranteRepository palestranteRepository) {
        this.eventoRepository = eventoRepository;
        this.participanteRepository = participanteRepository;
        this.palestranteRepository = palestranteRepository;
    }

    @Transactional(readOnly = true)
    public PageDto<EventoResponseDto> listar(Pageable pageable) {
        return PageDto.from(eventoRepository.findAll(pageable).map(this::paraResponse));
    }

    @Transactional(readOnly = true)
    public EventoResponseDto buscarPorId(Long id) {
        return paraResponse(buscarEntidade(id));
    }

    @Transactional
    public EventoResponseDto criar(EventoRequestDto dto) {
        Evento e = new Evento();
        aplicarCampos(e, dto);
        Evento salvo = eventoRepository.save(e);
        bindParticipantes(salvo, dto.getParticipanteIds());
        bindPalestrantes(salvo, dto.getPalestranteIds());
        return paraResponse(salvo);
    }

    @Transactional
    public EventoResponseDto atualizar(Long id, EventoRequestDto dto) {
        Evento e = buscarEntidade(id);
        aplicarCampos(e, dto);
        bindParticipantes(e, dto.getParticipanteIds());
        bindPalestrantes(e, dto.getPalestranteIds());
        return paraResponse(e);
    }

    @Transactional
    public void remover(Long id) {
        Evento e = buscarEntidade(id);
        limparRelacionamentos(e);
        eventoRepository.delete(e);
    }

    @Transactional(readOnly = true)
    public PageDto<EventoResponseDto> buscarPorIntervaloDatas(LocalDateTime inicio, LocalDateTime fim, Pageable pageable) {
        Page<EventoResponseDto> map = eventoRepository.findByDataBetween(inicio, fim, pageable).map(this::paraResponse);
        return PageDto.from(map);
    }

    @Transactional(readOnly = true)
    public PageDto<EventoResponseDto> buscarPorTrechoLocal(String trecho, Pageable pageable) {
        return PageDto.from(eventoRepository.findByLocalContainingIgnoreCase(trecho, pageable).map(this::paraResponse));
    }

    @Transactional(readOnly = true)
    public PageDto<EventoResponseDto> buscarPorTrechoNome(String trecho, Pageable pageable) {
        return PageDto.from(eventoRepository.findByNomeContainingIgnoreCase(trecho, pageable).map(this::paraResponse));
    }

    @Transactional(readOnly = true)
    public PageDto<EventoResumoResponse> listarResumo(Pageable pageable) {
        return PageDto.from(eventoRepository.findAllResumo(pageable).map(this::paraResumo));
    }

    @Transactional(readOnly = true)
    public PageDto<EventoResumoResponse> buscarResumoPorTrechoNome(String trecho, Pageable pageable) {
        return PageDto.from(eventoRepository.findResumoByNomeContaining(trecho, pageable).map(this::paraResumo));
    }

    private Evento buscarEntidade(Long id) {
        return eventoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evento não encontrado: id=" + id));
    }

    private EventoResponseDto paraResponse(Evento e) {
        EventoResponseDto dto = new EventoResponseDto();
        dto.setId(e.getId());
        dto.setNome(e.getNome());
        dto.setData(e.getData());
        dto.setLocal(e.getLocal());
        dto.setDescricao(e.getDescricao());
        dto.setParticipanteIds(e.getParticipantes().stream().map(Participante::getId).collect(Collectors.toSet()));
        dto.setPalestranteIds(e.getPalestrantes().stream().map(Palestrante::getId).collect(Collectors.toSet()));
        return dto;
    }

    private EventoResumoResponse paraResumo(EventoResumoProjection projection) {
        return new EventoResumoResponse(projection.getNome(), projection.getData());
    }

    private static Set<Long> idsOuVazio(Set<Long> ids) {
        return ids == null ? Collections.emptySet() : ids;
    }

    private static void aplicarCampos(Evento e, EventoRequestDto dto) {
        e.setNome(dto.getNome());
        e.setData(dto.getData());
        e.setLocal(dto.getLocal());
        e.setDescricao(dto.getDescricao());
    }

    private void bindParticipantes(Evento evento, Set<Long> ids) {
        for (Participante p : new HashSet<>(evento.getParticipantes())) {
            p.getEventos().remove(evento);
        }
        evento.getParticipantes().clear();
        for (Long pid : idsOuVazio(ids)) {
            Participante p = participanteRepository.findById(pid)
                    .orElseThrow(() -> new ResourceNotFoundException("Participante não encontrado: id=" + pid));
            evento.getParticipantes().add(p);
            p.getEventos().add(evento);
        }
    }

    private void bindPalestrantes(Evento evento, Set<Long> ids) {
        for (Palestrante p : new HashSet<>(evento.getPalestrantes())) {
            p.getEventos().remove(evento);
        }
        evento.getPalestrantes().clear();
        for (Long pid : idsOuVazio(ids)) {
            Palestrante p = palestranteRepository.findById(pid)
                    .orElseThrow(() -> new ResourceNotFoundException("Palestrante não encontrado: id=" + pid));
            evento.getPalestrantes().add(p);
            p.getEventos().add(evento);
        }
    }

    private static void limparRelacionamentos(Evento e) {
        for (Participante p : new HashSet<>(e.getParticipantes())) {
            p.getEventos().remove(e);
        }
        e.getParticipantes().clear();
        for (Palestrante p : new HashSet<>(e.getPalestrantes())) {
            p.getEventos().remove(e);
        }
        e.getPalestrantes().clear();
    }
}
