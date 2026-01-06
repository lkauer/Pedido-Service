package com.example.pedido_service.infra.repository;

import com.example.pedido_service.domain.entity.Pedido;
import com.example.pedido_service.domain.repository.PedidoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PedidoRepositoryImpl implements PedidoRepository {

    private final PedidoJpaRepository jpaRepository;

    public PedidoRepositoryImpl(PedidoJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Pedido salvar(Pedido pedido) {
        return jpaRepository.save(pedido);
    }

    @Override
    public Optional<Pedido> buscarPorId(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Pedido> listarTodos() {
        return jpaRepository.findAll();
    }
}
