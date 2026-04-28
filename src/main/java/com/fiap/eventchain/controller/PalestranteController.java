package com.fiap.eventchain.controller;

import com.fiap.eventchain.dto.PageDto;
import com.fiap.eventchain.dto.PalestranteRequestDto;
import com.fiap.eventchain.dto.PalestranteResponseDto;
import com.fiap.eventchain.service.PalestranteService;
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
@RequestMapping("/palestrantes")
public class PalestranteController {

    private final PalestranteService palestranteService;

    public PalestranteController(PalestranteService palestranteService) {
        this.palestranteService = palestranteService;
    }

    @GetMapping
    public PageDto<PalestranteResponseDto> listar(
            @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return palestranteService.listar(pageable);
    }

    @GetMapping("/{id}")
    public PalestranteResponseDto buscar(@PathVariable Long id) {
        return palestranteService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PalestranteResponseDto criar(@RequestBody @Valid PalestranteRequestDto dto) {
        return palestranteService.criar(dto);
    }

    @PutMapping("/{id}")
    public PalestranteResponseDto atualizar(@PathVariable Long id, @RequestBody @Valid PalestranteRequestDto dto) {
        return palestranteService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        palestranteService.remover(id);
    }

    @GetMapping("/busca/especialidade")
    public PageDto<PalestranteResponseDto> buscarPorEspecialidade(
            @RequestParam @NotBlank String trecho,
            @PageableDefault(size = 10, sort = "nome") Pageable pageable) {
        return palestranteService.buscarPorTrechoEspecialidade(trecho, pageable);
    }

    @GetMapping("/busca/nome")
    public PageDto<PalestranteResponseDto> buscarPorNome(
            @RequestParam @NotBlank String trecho,
            @PageableDefault(size = 10, sort = "nome") Pageable pageable) {
        return palestranteService.buscarPorTrechoNome(trecho, pageable);
    }

    @GetMapping("/busca/evento/{eventoId}")
    public PageDto<PalestranteResponseDto> buscarPorEvento(
            @PathVariable Long eventoId,
            @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return palestranteService.buscarPorEvento(eventoId, pageable);
    }
}
