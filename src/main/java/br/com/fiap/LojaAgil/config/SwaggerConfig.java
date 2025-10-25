package br.com.fiap.LojaAgil.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Loja Agil!",
                version = "v1",
                description = "Api de gestão de uma venda de comida",
                contact = @Contact(name = "Loja Agil", email = "api@lojaAgil.com.br")
        ),
        servers = {@Server(url = "http://localhost:8080",description = "LOCAL"),
                @Server(url = "http://lojaAgil.ambiente.qa.intranet",description = "QA"),},
        tags = {
                @Tag(name = "Loja",description = "Sistema de stoque de compras")
        }
)
public class SwaggerConfig {
}
