package com.example.api_restful.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ComentarioDTO {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @NotBlank(message = "O texto do comentario nao pode estar em branco.")
    private String texto;

    @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private LocalDateTime dataCriacao;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long autorId;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String nomeAutor;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long chamadoId;
}
