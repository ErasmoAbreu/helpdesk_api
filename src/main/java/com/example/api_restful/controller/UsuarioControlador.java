package com.example.api_restful.controller;

import com.example.api_restful.exception.ResourceNotFoundException;
import com.example.api_restful.model.Usuario;
import com.example.api_restful.model.enums.Perfil;
import com.example.api_restful.repository.UsuarioRepositorio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/usuarios")
@Tag(name = "Usuarios", description = "API para gerenciamento de usuarios")
@SecurityRequirement(name = "bearerAuth")
public class UsuarioControlador {

    private final UsuarioRepositorio usuarioRepositorio;
    private final PasswordEncoder passwordEncoder;

    public UsuarioControlador(UsuarioRepositorio usuarioRepositorio, PasswordEncoder passwordEncoder) {
        this.usuarioRepositorio = usuarioRepositorio;
        this.passwordEncoder = passwordEncoder;
    }

    @Operation(
            summary = "Cria um novo usuario",
            description = "Cria um novo usuario com o perfil USUARIO e senha criptografada.",
            security = {}
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Usuario criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados de usuario invalidos"),
            @ApiResponse(responseCode = "409", description = "E-mail ja cadastrado")
    })
    @PostMapping
    public ResponseEntity<Usuario> criarUsuario(@Valid @RequestBody Usuario usuario) {
        if (usuarioRepositorio.findByEmail(usuario.getEmail()).isPresent()) {
            throw new DataIntegrityViolationException("Ja existe um usuario cadastrado com este e-mail.");
        }

        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        usuario.setPerfis(Set.of(Perfil.USUARIO));
        Usuario novoUsuario = usuarioRepositorio.save(usuario);
        return new ResponseEntity<>(novoUsuario, HttpStatus.CREATED);
    }

    @Operation(summary = "Lista todos os usuarios", description = "Apenas administradores podem listar todos os usuarios.")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<Usuario> listarUsuarios() {
        return usuarioRepositorio.findAll();
    }

    @Operation(summary = "Busca um usuario por ID", description = "Disponivel para administradores ou para o proprio usuario.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario encontrado"),
            @ApiResponse(responseCode = "403", description = "Acesso negado"),
            @ApiResponse(responseCode = "404", description = "Usuario nao encontrado com o ID fornecido")
    })
    @PreAuthorize("hasRole('ADMIN') or #id == authentication.principal.id")
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarUsuarioPorId(@PathVariable Long id) {
        Usuario usuario = usuarioRepositorio.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario nao encontrado com o ID: " + id));
        return ResponseEntity.ok(usuario);
    }

    @Operation(summary = "Atualiza um usuario", description = "Disponivel para administradores ou para o proprio usuario.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados de usuario invalidos"),
            @ApiResponse(responseCode = "403", description = "Acesso negado"),
            @ApiResponse(responseCode = "404", description = "Usuario nao encontrado com o ID fornecido")
    })
    @PreAuthorize("hasRole('ADMIN') or #id == authentication.principal.id")
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> atualizarUsuario(@PathVariable Long id, @Valid @RequestBody Usuario detalhesUsuario) {
        Usuario usuario = usuarioRepositorio.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario nao encontrado com o ID: " + id));

        usuarioRepositorio.findByEmail(detalhesUsuario.getEmail())
                .filter(usuarioExistente -> !usuarioExistente.getId().equals(id))
                .ifPresent(usuarioExistente -> {
                    throw new DataIntegrityViolationException("Ja existe um usuario cadastrado com este e-mail.");
                });

        usuario.setNome(detalhesUsuario.getNome());
        usuario.setEmail(detalhesUsuario.getEmail());

        if (detalhesUsuario.getSenha() != null && !detalhesUsuario.getSenha().isBlank()) {
            usuario.setSenha(passwordEncoder.encode(detalhesUsuario.getSenha()));
        }

        final Usuario usuarioAtualizado = usuarioRepositorio.save(usuario);
        return ResponseEntity.ok(usuarioAtualizado);
    }

    @Operation(summary = "Deleta um usuario", description = "Disponivel para administradores ou para o proprio usuario.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Usuario deletado com sucesso"),
            @ApiResponse(responseCode = "403", description = "Acesso negado"),
            @ApiResponse(responseCode = "404", description = "Usuario nao encontrado com o ID fornecido")
    })
    @PreAuthorize("hasRole('ADMIN') or #id == authentication.principal.id")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuario(@PathVariable Long id) {
        Usuario usuario = usuarioRepositorio.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario nao encontrado com o ID: " + id));

        usuarioRepositorio.delete(usuario);
        return ResponseEntity.noContent().build();
    }
}
