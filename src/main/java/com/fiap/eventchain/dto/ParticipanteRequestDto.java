package com.fiap.eventchain.dto;

import com.fiap.eventchain.validation.CpfValido;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ParticipanteRequestDto {

    @NotBlank
    @Size(max = 200)
    private String nome;

    @NotBlank
    @Email
    @Size(max = 200)
    private String email;

    @NotBlank
    @CpfValido
    @Size(max = 14)
    private String cpf;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
