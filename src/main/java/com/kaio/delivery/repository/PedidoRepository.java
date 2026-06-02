package com.kaio.delivery.repository;

import com.kaio.delivery.model.Pedido;
import com.kaio.delivery.model.StatusPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByCliente(String cliente);
    List<Pedido> findByStatus(StatusPedido status);
}
