package com.example.api_restful.service.impl;

import com.example.api_restful.dto.ComentarioDTO;
import com.example.api_restful.exception.AccessDeniedException;
import com.example.api_restful.exception.ResourceNotFoundException;
import com.example.api_restful.model.Chamado;
import com.example.api_restful.model.Comentario;
import com.example.api_restful.model.Usuario;
import com.example.api_restful.model.enums.Perfil;
import com.example.api_restful.repository.ChamadoRepositorio;
import com.example.api_restful.repository.ComentarioRepositorio;
import com.example.api_restful.security.UtilDoContextoDeSeguranca;
import com.example.api_restful.service.ComentarioServico;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ComentarioServicoImpl implements ComentarioServico {

    private final ComentarioRepositorio comentarioRepositorio;
    private final ChamadoRepositorio chamadoRepositorio;

    public ComentarioServicoImpl(ComentarioRepositorio comentarioRepositorio, ChamadoRepositorio chamadoRepositorio) {
        this.comentarioRepositorio = comentarioRepositorio;
        this.chamadoRepositorio = chamadoRepositorio;
    }

    @Override
    public List<ComentarioDTO> findByChamadoId(Long chamadoId) {
        Chamado chamado = chamadoRepositorio.findById(chamadoId)
                .orElseThrow(() -> new ResourceNotFoundException("Chamado nao encontrado com o ID: " + chamadoId));
        validaPermissaoSobreChamado(chamado, "visualizar os comentarios de");

        return comentarioRepositorio.findByChamado(chamado).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ComentarioDTO addComentario(Long chamadoId, ComentarioDTO comentarioDTO) {
        Chamado chamado = chamadoRepositorio.findById(chamadoId)
                .orElseThrow(() -> new ResourceNotFoundException("Chamado nao encontrado com o ID: " + chamadoId));
        validaPermissaoSobreChamado(chamado, "comentar");

        Usuario autor = UtilDoContextoDeSeguranca.getAuthenticatedUser();

        Comentario comentario = fromDTO(comentarioDTO);
        comentario.setChamado(chamado);
        comentario.setAutor(autor);

        Comentario novoComentario = comentarioRepositorio.save(comentario);
        return toDTO(novoComentario);
    }

    private void validaPermissaoSobreChamado(Chamado chamado, String acao) {
        Usuario usuarioLogado = UtilDoContextoDeSeguranca.getAuthenticatedUser();
        boolean usuarioEhAdmin = usuarioLogado.getPerfis().contains(Perfil.ADMIN);
        boolean usuarioEhSolicitante = chamado.getSolicitante() != null
                && chamado.getSolicitante().getId() != null
                && chamado.getSolicitante().getId().equals(usuarioLogado.getId());

        if (!usuarioEhAdmin && !usuarioEhSolicitante) {
            throw new AccessDeniedException("Acesso negado: Voce nao tem permissao para " + acao + " este chamado.");
        }
    }

    private ComentarioDTO toDTO(Comentario comentario) {
        ComentarioDTO dto = new ComentarioDTO();
        dto.setId(comentario.getId());
        dto.setTexto(comentario.getTexto());
        dto.setDataCriacao(comentario.getDataCriacao());
        dto.setAutorId(comentario.getAutor().getId());
        dto.setNomeAutor(comentario.getAutor().getNome());
        dto.setChamadoId(comentario.getChamado().getId());
        return dto;
    }

    private Comentario fromDTO(ComentarioDTO dto) {
        Comentario comentario = new Comentario();
        comentario.setTexto(dto.getTexto());
        return comentario;
    }
}
