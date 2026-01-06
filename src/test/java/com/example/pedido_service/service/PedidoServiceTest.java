package com.example.pedido_service.service;

import com.example.pedido_service.domain.entity.Pedido;
import com.example.pedido_service.domain.repository.PedidoRepository;
import com.example.pedido_service.dto.PedidoRequest;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

class PedidoServiceTest {

    private final PedidoRepository pedidoRepository = Mockito.mock(PedidoRepository.class);
    private final PedidoService pedidoService = new PedidoService(pedidoRepository);

    @Test
    void deveCriarPedidoComSucesso() {
        PedidoRequest request = new PedidoRequest();

        request.setDescricao("Pedido de teste");
        request.setValor(new BigDecimal("100.00"));

        Mockito.when(pedidoRepository.salvar(any()))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Pedido pedido = pedidoService.criarPedido(request);

        assertNotNull(pedido);
        assertEquals("Pedido de teste", pedido.getDescricao());
        assertEquals(new BigDecimal("100.00"), pedido.getValor());
    }
}
