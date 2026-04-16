package com.example.api_restful.controller;

import com.example.api_restful.model.Usuario;
import com.example.api_restful.model.enums.Perfil;
import com.example.api_restful.repository.ChamadoRepositorio;
import com.example.api_restful.repository.ComentarioRepositorio;
import com.example.api_restful.repository.UsuarioRepositorio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Set;

@RestController
@Profile("dev")
@RequestMapping("/dev")
@Tag(name = "Dev", description = "Operacoes auxiliares para ambiente de desenvolvimento")
public class DevControlador {

    private final ComentarioRepositorio comentarioRepositorio;
    private final ChamadoRepositorio chamadoRepositorio;
    private final UsuarioRepositorio usuarioRepositorio;
    private final PasswordEncoder passwordEncoder;

    public DevControlador(
            ComentarioRepositorio comentarioRepositorio,
            ChamadoRepositorio chamadoRepositorio,
            UsuarioRepositorio usuarioRepositorio,
            PasswordEncoder passwordEncoder
    ) {
        this.comentarioRepositorio = comentarioRepositorio;
        this.chamadoRepositorio = chamadoRepositorio;
        this.usuarioRepositorio = usuarioRepositorio;
        this.passwordEncoder = passwordEncoder;
    }

    @Operation(summary = "Restaura os dados de desenvolvimento para o estado inicial", security = {})
    @PostMapping("/reset")
    public ResponseEntity<Map<String, String>> reset() {
        comentarioRepositorio.deleteAll();
        chamadoRepositorio.deleteAll();
        usuarioRepositorio.deleteAll();

        Usuario admin = new Usuario();
        admin.setNome("Admin Teste");
        admin.setEmail("admin@email.com");
        admin.setSenha(passwordEncoder.encode("12345"));
        admin.setPerfis(Set.of(Perfil.ADMIN, Perfil.USUARIO));
        usuarioRepositorio.save(admin);

        return ResponseEntity.ok(Map.of("message", "Ambiente de desenvolvimento reiniciado com sucesso."));
    }
}
