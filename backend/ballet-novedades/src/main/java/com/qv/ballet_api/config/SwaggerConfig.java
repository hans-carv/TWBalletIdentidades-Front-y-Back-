package com.qv.ballet_api.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.OAuthFlow;
import io.swagger.v3.oas.annotations.security.OAuthFlows;
import io.swagger.v3.oas.annotations.security.OAuthScope;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(title = "Ballet API", version = "1.0", description = "API para gestión de asientos de Teatro"),
        security = {@SecurityRequirement(name = "oauth2_security")} // Le cambiamos el nombre al candado
)
@SecurityScheme(
        name = "oauth2_security", // Coincide con el nombre de arriba
        type = SecuritySchemeType.OAUTH2, // Ahora es tipo OAuth2, no solo HTTP
        flows = @OAuthFlows(
                authorizationCode = @OAuthFlow(
                        // Aquí está la ruta hacia tu Microservicio A (Identidad)
                        authorizationUrl = "http://localhost:8080/oauth2/authorize",
                        tokenUrl = "http://localhost:8080/oauth2/token",
                        scopes = {
                                @OAuthScope(name = "openid", description = "OpenID Connect"),
                                @OAuthScope(name = "read", description = "Lectura de datos")
                        }
                )
        )
)
public class SwaggerConfig {
}