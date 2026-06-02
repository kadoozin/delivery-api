package com.kaio.delivery.service;

import com.kaio.delivery.exception.PedidoNotFoundException;
import com.kaio.delivery.model.Pedido;
import com.kaio.delivery.model.StatusPedido;
import com.kaio.delivery.repository.PedidoRepository;
import com.kaio.delivery.service.strategy.FreteContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final FreteContext freteContext;

    public PedidoService(PedidoRepository pedidoRepository, FreteContext freteContext) {
        this.pedidoRepository = pedidoRepository;
        this.freteContext = freteContext;
    }

    public PedidoDTO.PedidoResponse criar(PedidoDTO.CriarPedidoRequest request) {
        BigDecimal valorFrete = freteContext.calcularFrete(
                request.tipoEntregador(),
                request.valorProdutos()
        );

        Pedido pedido = Pedido.builder()
                .cliente(request.cliente())
                .enderecoEntrega(request.enderecoEntrega())
                .valorProdutos(request.valorProdutos())
                .tipoEntregador(request.tipoEntregador())
                .valorFrete(valorFrete)
                .valorTotal(request.valorProdutos().add(valorFrete))
                .build();

        return toResponse(pedidoRepository.save(pedido));
    }

    @Transactional(readOnly = true)
    public PedidoDTO.PedidoResponse buscarPorId(Long id) {
        return toResponse(findOrThrow(id));
    }

    @Transactional(readOnly = true)
    public List<PedidoDTO.PedidoResponse> listarTodos() {
        return pedidoRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<PedidoDTO.PedidoResponse> listarPorStatus(StatusPedido status) {
        return pedidoRepository.findByStatus(status).stream()
                .map(this::toResponse)
                .toList();
    }

    public PedidoDTO.PedidoResponse atualizarStatus(Long id, PedidoDTO.AtualizarStatusRequest request) {
        Pedido pedido = findOrThrow(id);
        pedido.setStatus(request.status());
        return toResponse(pedidoRepository.save(pedido));
    }

    public void cancelar(Long id) {
        Pedido pedido = findOrThrow(id);
        pedido.setStatus(StatusPedido.CANCELADO);
        pedidoRepository.save(pedido);
    }

    private Pedido findOrThrow(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new PedidoNotFoundException(id));
    }

    private PedidoDTO.PedidoResponse toResponse(Pedido pedido) {
        return new PedidoDTO.PedidoResponse(
                pedido.getId(),
                pedido.getCliente(),
                pedido.getEnderecoEntrega(),
                pedido.getValorProdutos(),
                pedido.getTipoEntregador(),
                pedido.getStatus(),
                pedido.getValorFrete(),
                pedido.getValorTotal(),
                pedido.getCriadoEm(),
                pedido.getAtualizadoEm()
        );
    }
}
