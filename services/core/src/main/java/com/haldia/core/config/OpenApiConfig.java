package com.haldia.core.config;


import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.core.jackson.ModelResolver;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
  @Value("${server.servlet.context-path}")
  private String contextPath;
  @Bean
  public OpenAPI customOpenApi() {
    final String securitySchemeName = "bearerAuth";

    return new OpenAPI()
        .info(new Info().title("My API").version("1.0"))
        .components(new Components().addSecuritySchemes(
            securitySchemeName,
            new SecurityScheme()
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT")
                .in(SecurityScheme.In.HEADER)
                .name("Authorization")
        ))
        .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
        .addServersItem(new Server()
            .url(contextPath));
  }


  @Bean
  public ModelResolver modelResolver(ObjectMapper objectMapper) {
    return new ModelResolver(objectMapper);
  }

}
