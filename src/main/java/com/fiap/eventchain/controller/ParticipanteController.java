package com.fiap.eventchain.controller;

import com.fiap.eventchain.dto.PageDto;
import com.fiap.eventchain.dto.ParticipanteRequestDto;
import com.fiap.eventchain.dto.ParticipanteResponseDto;
import com.fiap.eventchain.service.ParticipanteService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/participantes")
public class ParticipanteController {

    private final ParticipanteService participanteService;

    public ParticipanteController(ParticipanteService participanteService) {
        this.participanteService = participanteService;
    }

    @GetMapping
    public PageDto<ParticipanteResponseDto> listar(
            @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return participanteService.listar(pageable);
    }

    @GetMapping("/{id}")
    public ParticipanteResponseDto buscar(@PathVariable Long id) {
        return participanteService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ParticipanteResponseDto criar(@RequestBody @Valid ParticipanteRequestDto dto) {
        return participanteService.criar(dto);
    }

    @PutMapping("/{id}")
    public ParticipanteResponseDto atualizar(@PathVariable Long id, @RequestBody @Valid ParticipanteRequestDto dto) {
        return participanteService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        participanteService.remover(id);
    }

    @GetMapping("/busca/nome")
    public PageDto<ParticipanteResponseDto> buscarPorNome(
            @RequestParam @NotBlank String trecho,
            @PageableDefault(size = 10, sort = "nome") Pageable pageable) {
        return participanteService.buscarPorTrechoNome(trecho, pageable);
    }

    @GetMapping("/busca/email")
    public PageDto<ParticipanteResponseDto> buscarPorEmail(
            @RequestParam @NotBlank String trecho,
            @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return participanteService.buscarPorTrechoEmail(trecho, pageable);
    }

    @GetMapping("/busca/evento/{eventoId}")
    public PageDto<ParticipanteResponseDto> buscarPorEvento(
            @PathVariable Long eventoId,
            @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return participanteService.buscarPorEvento(eventoId, pageable);
    }
}
