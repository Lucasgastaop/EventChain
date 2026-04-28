package com.fiap.eventchain.service;

import com.fiap.eventchain.config.ResourceNotFoundException;
import com.fiap.eventchain.dto.PageDto;
import com.fiap.eventchain.dto.ParticipanteRequestDto;
import com.fiap.eventchain.dto.ParticipanteResponseDto;
import com.fiap.eventchain.entity.Evento;
import com.fiap.eventchain.entity.Participante;
import com.fiap.eventchain.repository.ParticipanteRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;

@Service
public class ParticipanteService {

    private final ParticipanteRepository participanteRepository;

    public ParticipanteService(ParticipanteRepository participanteRepository) {
        this.participanteRepository = participanteRepository;
    }

    @Transactional(readOnly = true)
    public PageDto<ParticipanteResponseDto> listar(Pageable pageable) {
        return PageDto.from(participanteRepository.findAll(pageable).map(this::paraResponse));
    }

    @Transactional(readOnly = true)
    public ParticipanteResponseDto buscarPorId(Long id) {
        return paraResponse(buscarEntidade(id));
    }

    @Transactional
    public ParticipanteResponseDto criar(ParticipanteRequestDto dto) {
        Participante p = new Participante();
        aplicarCampos(p, dto);
        return paraResponse(participanteRepository.save(p));
    }

    @Transactional
    public ParticipanteResponseDto atualizar(Long id, ParticipanteRequestDto dto) {
        Participante p = buscarEntidade(id);
        aplicarCampos(p, dto);
        return paraResponse(p);
    }

    @Transactional
    public void remover(Long id) {
        Participante p = buscarEntidade(id);
        for (Evento e : new HashSet<>(p.getEventos())) {
            e.getParticipantes().remove(p);
            p.getEventos().remove(e);
        }
        participanteRepository.delete(p);
    }

    @Transactional(readOnly = true)
    public PageDto<ParticipanteResponseDto> buscarPorTrechoNome(String trecho, Pageable pageable) {
        return PageDto.from(participanteRepository.findByNomeContainingIgnoreCase(trecho, pageable)
                .map(this::paraResponse));
    }

    @Transactional(readOnly = true)
    public PageDto<ParticipanteResponseDto> buscarPorTrechoEmail(String trecho, Pageable pageable) {
        return PageDto.from(participanteRepository.findByEmailContainingIgnoreCase(trecho, pageable)
                .map(this::paraResponse));
    }

    @Transactional(readOnly = true)
    public PageDto<ParticipanteResponseDto> buscarPorEvento(Long eventoId, Pageable pageable) {
        return PageDto.from(participanteRepository.findByEventoId(eventoId, pageable)
                .map(this::paraResponse));
    }

    private Participante buscarEntidade(Long id) {
        return participanteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Participante não encontrado: id=" + id));
    }

    private ParticipanteResponseDto paraResponse(Participante p) {
        ParticipanteResponseDto dto = new ParticipanteResponseDto();
        dto.setId(p.getId());
        dto.setNome(p.getNome());
        dto.setEmail(p.getEmail());
        dto.setCpf(p.getCpf());
        return dto;
    }

    private static void aplicarCampos(Participante p, ParticipanteRequestDto dto) {
        p.setNome(dto.getNome());
        p.setEmail(dto.getEmail());
        p.setCpf(apenasDigitos(dto.getCpf()));
    }

    private static String apenasDigitos(String cpf) {
        if (cpf == null) {
            return null;
        }
        return cpf.replaceAll("\\D", "");
    }
}
