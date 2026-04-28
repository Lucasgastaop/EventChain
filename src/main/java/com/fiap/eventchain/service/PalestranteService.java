package com.fiap.eventchain.service;

import com.fiap.eventchain.config.ResourceNotFoundException;
import com.fiap.eventchain.dto.PageDto;
import com.fiap.eventchain.dto.PalestranteRequestDto;
import com.fiap.eventchain.dto.PalestranteResponseDto;
import com.fiap.eventchain.entity.Evento;
import com.fiap.eventchain.entity.Palestrante;
import com.fiap.eventchain.repository.PalestranteRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;

@Service
public class PalestranteService {

    private final PalestranteRepository palestranteRepository;

    public PalestranteService(PalestranteRepository palestranteRepository) {
        this.palestranteRepository = palestranteRepository;
    }

    @Transactional(readOnly = true)
    public PageDto<PalestranteResponseDto> listar(Pageable pageable) {
        return PageDto.from(palestranteRepository.findAll(pageable).map(this::paraResponse));
    }

    @Transactional(readOnly = true)
    public PalestranteResponseDto buscarPorId(Long id) {
        return paraResponse(buscarEntidade(id));
    }

    @Transactional
    public PalestranteResponseDto criar(PalestranteRequestDto dto) {
        Palestrante p = new Palestrante();
        aplicarCampos(p, dto);
        return paraResponse(palestranteRepository.save(p));
    }

    @Transactional
    public PalestranteResponseDto atualizar(Long id, PalestranteRequestDto dto) {
        Palestrante p = buscarEntidade(id);
        aplicarCampos(p, dto);
        return paraResponse(p);
    }

    @Transactional
    public void remover(Long id) {
        Palestrante p = buscarEntidade(id);
        for (Evento e : new HashSet<>(p.getEventos())) {
            e.getPalestrantes().remove(p);
            p.getEventos().remove(e);
        }
        palestranteRepository.delete(p);
    }

    @Transactional(readOnly = true)
    public PageDto<PalestranteResponseDto> buscarPorTrechoEspecialidade(String trecho, Pageable pageable) {
        return PageDto.from(palestranteRepository.findByEspecialidadeContainingIgnoreCase(trecho, pageable)
                .map(this::paraResponse));
    }

    @Transactional(readOnly = true)
    public PageDto<PalestranteResponseDto> buscarPorTrechoNome(String trecho, Pageable pageable) {
        return PageDto.from(palestranteRepository.findByNomeContainingIgnoreCase(trecho, pageable)
                .map(this::paraResponse));
    }

    @Transactional(readOnly = true)
    public PageDto<PalestranteResponseDto> buscarPorEvento(Long eventoId, Pageable pageable) {
        return PageDto.from(palestranteRepository.findByEventoId(eventoId, pageable)
                .map(this::paraResponse));
    }

    private Palestrante buscarEntidade(Long id) {
        return palestranteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Palestrante não encontrado: id=" + id));
    }

    private PalestranteResponseDto paraResponse(Palestrante p) {
        PalestranteResponseDto dto = new PalestranteResponseDto();
        dto.setId(p.getId());
        dto.setNome(p.getNome());
        dto.setBio(p.getBio());
        dto.setEspecialidade(p.getEspecialidade());
        return dto;
    }

    private static void aplicarCampos(Palestrante p, PalestranteRequestDto dto) {
        p.setNome(dto.getNome());
        p.setBio(dto.getBio());
        p.setEspecialidade(dto.getEspecialidade());
    }
}
