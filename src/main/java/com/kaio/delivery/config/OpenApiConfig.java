package com.kaio.delivery.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Delivery API")
                        .description("""
                                API de delivery construída com Design Patterns:
                                - **Strategy**: cálculo de frete por tipo de entregador (Moto, Bicicleta, Carro)
                                - **Facade**: PedidoService orquestra repositório e cálculo sem expor complexidade
                                - **Singleton**: beans Spring gerenciados com instância única
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Kaio Cesar")
                                .url("https://github.com/kadoozin")
                        )
                );
    }
}
