package com.fiap.eventchain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;
import java.util.Set;

public class EventoResponseDto {

    private Long id;
    private String nome;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime data;

    private String local;
    private String descricao;
    private Set<Long> participanteIds;
    private Set<Long> palestranteIds;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Set<Long> getParticipanteIds() {
        return participanteIds;
    }

    public void setParticipanteIds(Set<Long> participanteIds) {
        this.participanteIds = participanteIds;
    }

    public Set<Long> getPalestranteIds() {
        return palestranteIds;
    }

    public void setPalestranteIds(Set<Long> palestranteIds) {
        this.palestranteIds = palestranteIds;
    }
}
