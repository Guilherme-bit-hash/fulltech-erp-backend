package com.pdv.usuario.dto;

import com.pdv.usuario.Perfil;
import java.time.LocalDateTime;

public class UsuarioResponse {
    private Long id;
    private String nome;
    private String login;
    private Perfil perfil;
    private boolean ativo;
    private LocalDateTime criadoEm;

    public UsuarioResponse(Long id, String nome, String login, Perfil perfil, boolean ativo, LocalDateTime criadoEm ){
        this.id = id;
        this.nome = nome;
        this.login = login;
        this.perfil = perfil;
        this.ativo = ativo;
        this.criadoEm = criadoEm;
        
    }

    public Long getId() { return id;}
    public String getNome () {return nome;}
    public String getLogin() {return login;}
    public Perfil getPerfil() { return perfil;}
    public boolean isativo() {return ativo;}
    public LocalDateTime getcriadoEm() { return criadoEm;}





}
