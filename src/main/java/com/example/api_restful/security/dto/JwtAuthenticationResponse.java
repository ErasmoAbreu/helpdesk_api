package com.example.api_restful.security.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class JwtAuthenticationResponse {
    @Schema(description = "JWT a ser usado no botao Authorize do Swagger. Informe apenas este valor.", example = "eyJhbGciOiJIUzUxMiJ9.exemplo.assinatura")
    private String accessToken;

    @Schema(description = "Tipo do token retornado pela API.", example = "Bearer")
    private String tokenType = "Bearer";

    public JwtAuthenticationResponse(String accessToken) {
        this.accessToken = accessToken;
    }
}
