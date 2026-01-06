package com.example.pedido_service.service;

import com.example.pedido_service.domain.entity.Pedido;
import com.example.pedido_service.domain.repository.PedidoRepository;
import com.example.pedido_service.dto.PedidoRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public Pedido criarPedido(PedidoRequest request) {

        if (request.getValor() == null || request.getValor().signum() <= 0) {
            throw new IllegalArgumentException("Valor do pedido deve ser maior que zero");
        }

        Pedido pedido = new Pedido(
                request.getDescricao(),
                request.getValor()
        );

        return pedidoRepository.salvar(pedido);
    }

    public List<Pedido> listarPedidos() {
        return pedidoRepository.listarTodos();
    }

    public Pedido buscarPorId(Long id) {
        return pedidoRepository.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
    }
}
