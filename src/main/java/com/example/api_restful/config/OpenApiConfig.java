package com.example.api_restful.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "API de HelpDesk",
                version = "v1",
                description = "API para gerenciamento de chamados de suporte tecnico. "
                        + "No Swagger, use o botao Authorize e informe apenas o valor de accessToken retornado pelo endpoint /login."
        ),
        security = @SecurityRequirement(name = "bearerAuth")
)
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        scheme = "bearer",
        description = "Autenticacao JWT via header Authorization. "
                + "No modal Authorize, cole apenas o valor de accessToken, sem incluir o prefixo Bearer."
)
public class OpenApiConfig {
}
