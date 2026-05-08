package com.pdv.usuario;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.pdv.usuario.dto.UsuarioCreateRequest;
import com.pdv.usuario.dto.UsuarioResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }
   
   @PostMapping
   @ResponseStatus(HttpStatus.CREATED)
   public UsuarioResponse criar (@RequestBody @Valid UsuarioCreateRequest req) {
      return usuarioService.criar(req);
   }

   @GetMapping
    public List<UsuarioResponse> listar() {
        return usuarioService.listar();
   }
}