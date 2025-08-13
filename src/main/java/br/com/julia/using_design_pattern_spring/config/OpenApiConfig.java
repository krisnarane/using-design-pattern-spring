package br.com.julia.using_design_pattern_spring.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;

/**
 * Configurações e metadados da documentação OpenAPI/Swagger.
 * A UI estará disponível em /swagger-ui.html e a especificação em /v3/api-docs
 */
@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "API de Clientes",
        version = "v1",
        description = "API para gestão de clientes utilizando padrões de projeto (DIO Santander Bootcamp)",
        contact = @Contact(name = "Julia Krisnarane", email = "jkrisnarane@gmail.com"),
        license = @License(name = "Apache 2.0", url = "https://www.apache.org/licenses/LICENSE-2.0")
    ),
    servers = {
        @Server(url = "http://localhost:8080", description = "Servidor Local")
    }
)
public class OpenApiConfig {
    // Customizações adicionais (ex: @Bean OpenAPI) podem ser adicionadas aqui se necessário
}
