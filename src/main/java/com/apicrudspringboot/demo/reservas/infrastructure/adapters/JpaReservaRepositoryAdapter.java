package com.apicrudspringboot.demo.reservas.infrastructure.adapters;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.apicrudspringboot.demo.reservas.application.ports.out.ReservaRepositoryPort;
import com.apicrudspringboot.demo.reservas.domain.model.Reserva;
import com.apicrudspringboot.demo.reservas.infrastructure.entities.ReservaEntity;
import com.apicrudspringboot.demo.reservas.infrastructure.mappers.ReservaMapper;
import com.apicrudspringboot.demo.reservas.infrastructure.repositories.JpaReservaRepository;

@Component
public class JpaReservaRepositoryAdapter implements ReservaRepositoryPort {

    private final JpaReservaRepository jpaRepo;

    public JpaReservaRepositoryAdapter(JpaReservaRepository jpaRepo) {
        this.jpaRepo = jpaRepo;
    }

    @Override
    public List<Reserva> findAll() {
        return jpaRepo.findAll().stream().map(ReservaMapper::toModel).collect(Collectors.toList());
    }

    @Override
    public Optional<Reserva> findById(Long id) {
        return jpaRepo.findById(id).map(ReservaMapper::toModel);
    }

    @Override
    public Reserva save(Reserva reserva) {
        ReservaEntity e = ReservaMapper.toEntity(reserva);
        e = jpaRepo.save(e);
        return ReservaMapper.toModel(e);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepo.deleteById(id);
    }

    @Override
    public List<Reserva> findByClienteId(Long clienteId) {
        return jpaRepo.findByClienteId(clienteId).stream().map(ReservaMapper::toModel).collect(Collectors.toList());
    }
}
