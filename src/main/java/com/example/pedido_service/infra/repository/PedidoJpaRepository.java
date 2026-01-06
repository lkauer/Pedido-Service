package com.example.pedido_service.infra.repository;

import com.example.pedido_service.domain.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoJpaRepository extends JpaRepository<Pedido, Long> {
}
