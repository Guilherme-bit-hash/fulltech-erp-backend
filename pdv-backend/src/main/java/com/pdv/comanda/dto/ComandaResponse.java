package com.pdv.comanda.dto;

public class ComandaResponse {

    private Long id;
    private Integer numero;
    private String status;

    public ComandaResponse(Long id, Integer numero, String status) {
        this.id = id;
        this.numero = numero;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Integer getNumero() {
        return numero;
    }

    public String getStatus() {
        return status;
    }
}