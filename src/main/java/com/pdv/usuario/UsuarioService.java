package com.pdv.usuario;

import com.pdv.usuario.dto.UsuarioCreateRequest;
import com.pdv.usuario.dto.UsuarioResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioResponse criar(UsuarioCreateRequest req) {
        usuarioRepository.findByLogin(req.getLogin())
                .ifPresent(u -> {
                    throw new ResponseStatusException(HttpStatus.CONFLICT, "Login já existe");
                });

        Usuario usuario = new Usuario();
        usuario.setNome(req.getNome());
        usuario.setLogin(req.getLogin());
        usuario.setPerfil(req.getPerfil());

        String hash = passwordEncoder.encode(req.getSenha());
        usuario.setSenhaHash(hash);

        Usuario salvo = usuarioRepository.save(usuario);

        return new UsuarioResponse(
                salvo.getId(),
                salvo.getNome(),
                salvo.getLogin(),
                salvo.getPerfil(),
                salvo.isAtivo(),
                salvo.getCriadoEm()
        );
    }

    public List<UsuarioResponse> listar() {
        return usuarioRepository.findAll().stream()
                .map(u -> new UsuarioResponse(
                        u.getId(),
                        u.getNome(),
                        u.getLogin(),
                        u.getPerfil(),
                        u.isAtivo(),
                        u.getCriadoEm()
                ))
                .toList();
    }
}
