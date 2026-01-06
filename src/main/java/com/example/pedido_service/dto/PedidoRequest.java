package com.example.pedido_service.dto;

import java.math.BigDecimal;

public class PedidoRequest {

    private String descricao;
    private BigDecimal valor;

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getValor() {
        return valor;
    }
}
