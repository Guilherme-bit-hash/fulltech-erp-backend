package com.pdv.comanda.dto;

import jakarta.validation.constraints.NotNull;

public class ComandaDTO {

    @NotNull(message = "O número da comanda é obrigatório")
    private Integer numero;

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }
}