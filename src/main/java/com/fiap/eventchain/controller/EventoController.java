package com.fiap.eventchain.controller;

import com.fiap.eventchain.dto.EventoRequestDto;
import com.fiap.eventchain.dto.EventoResponseDto;
import com.fiap.eventchain.dto.EventoResumoResponse;
import com.fiap.eventchain.dto.PageDto;
import com.fiap.eventchain.service.EventoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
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

import java.time.LocalDateTime;

@Validated
@RestController
@RequestMapping("/eventos")
public class EventoController {

    private final EventoService eventoService;

    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @GetMapping
    public PageDto<EventoResponseDto> listar(
            @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return eventoService.listar(pageable);
    }

    @GetMapping("/{id}")
    public EventoResponseDto buscar(@PathVariable Long id) {
        return eventoService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventoResponseDto criar(@RequestBody @Valid EventoRequestDto dto) {
        return eventoService.criar(dto);
    }

    @PutMapping("/{id}")
    public EventoResponseDto atualizar(@PathVariable Long id, @RequestBody @Valid EventoRequestDto dto) {
        return eventoService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        eventoService.remover(id);
    }

    @GetMapping("/busca/intervalo")
    public PageDto<EventoResponseDto> buscarPorIntervalo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim,
            @PageableDefault(size = 10, sort = "data") Pageable pageable) {
        return eventoService.buscarPorIntervaloDatas(inicio, fim, pageable);
    }

    @GetMapping("/busca/local")
    public PageDto<EventoResponseDto> buscarPorLocal(
            @RequestParam @NotBlank String trecho,
            @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return eventoService.buscarPorTrechoLocal(trecho, pageable);
    }

    @GetMapping("/busca/nome")
    public PageDto<EventoResponseDto> buscarPorNome(
            @RequestParam @NotBlank String trecho,
            @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return eventoService.buscarPorTrechoNome(trecho, pageable);
    }

    @GetMapping("/resumo")
    public PageDto<EventoResumoResponse> listarResumo(
            @PageableDefault(size = 10, sort = "data") Pageable pageable) {
        return eventoService.listarResumo(pageable);
    }

    @GetMapping("/resumo/busca/nome")
    public PageDto<EventoResumoResponse> buscarResumoPorNome(
            @RequestParam @NotBlank String trecho,
            @PageableDefault(size = 10, sort = "data") Pageable pageable) {
        return eventoService.buscarResumoPorTrechoNome(trecho, pageable);
    }
}
