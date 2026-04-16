package com.example.api_restful.dto;

import com.example.api_restful.model.enums.Prioridade;
import com.example.api_restful.model.enums.Status;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ChamadoDTO {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private LocalDate dataAbertura = LocalDate.now();

    @JsonFormat(pattern = "dd/MM/yyyy")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private LocalDate dataFechamento;

    @NotNull(message = "A prioridade nao pode ser nula.")
    private Prioridade prioridade;

    @NotNull(message = "O status nao pode ser nulo.")
    private Status status;

    @NotBlank(message = "O titulo nao pode estar em branco.")
    private String titulo;

    @NotBlank(message = "A descricao nao pode estar em branco.")
    private String descricao;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long solicitanteId;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String nomeSolicitante;

    private Long tecnicoId;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String nomeTecnico;
}
