package com.example.pedido_service.domain.entity;

import com.example.pedido_service.domain.valueobject.StatusPedido;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descricao;

    private BigDecimal valor;

    @Enumerated(EnumType.STRING)
    private StatusPedido status;

    private LocalDateTime criadoEm;

    protected Pedido() {
        // construtor protegido para JPA
    }

    public Pedido(String descricao, BigDecimal valor) {
        this.descricao = descricao;
        this.valor = valor;
        this.status = StatusPedido.CRIADO;
        this.criadoEm = LocalDateTime.now();
    }

    // getters

    public Long getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }
}
