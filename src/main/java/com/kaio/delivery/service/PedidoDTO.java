package com.kaio.delivery.service;

import com.kaio.delivery.model.StatusPedido;
import com.kaio.delivery.model.TipoEntregador;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PedidoDTO {

    public record CriarPedidoRequest(
            @NotBlank(message = "Nome do cliente é obrigatório")
            String cliente,

            @NotBlank(message = "Endereço de entrega é obrigatório")
            String enderecoEntrega,

            @NotNull(message = "Valor dos produtos é obrigatório")
            @DecimalMin(value = "0.01", message = "Valor dos produtos deve ser maior que zero")
            BigDecimal valorProdutos,

            @NotNull(message = "Tipo do entregador é obrigatório")
            TipoEntregador tipoEntregador
    ) {}

    public record AtualizarStatusRequest(
            @NotNull(message = "Status é obrigatório")
            StatusPedido status
    ) {}

    public record PedidoResponse(
            Long id,
            String cliente,
            String enderecoEntrega,
            BigDecimal valorProdutos,
            TipoEntregador tipoEntregador,
            StatusPedido status,
            BigDecimal valorFrete,
            BigDecimal valorTotal,
            LocalDateTime criadoEm,
            LocalDateTime atualizadoEm
    ) {}
}
