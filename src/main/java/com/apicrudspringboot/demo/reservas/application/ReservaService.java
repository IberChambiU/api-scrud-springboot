package com.apicrudspringboot.demo.reservas.application;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.apicrudspringboot.demo.reservas.application.ports.in.ReservaServicePort;
import com.apicrudspringboot.demo.reservas.application.ports.out.ReservaRepositoryPort;
import com.apicrudspringboot.demo.reservas.domain.model.Reserva;

@Service
public class ReservaService implements ReservaServicePort {

    private final ReservaRepositoryPort repository;

    public ReservaService(ReservaRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public List<Reserva> getAll() { return repository.findAll(); }

    @Override
    public Optional<Reserva> getById(Long id) { return repository.findById(id); }

    @Override
    public Reserva create(Reserva reserva) { return repository.save(reserva); }

    @Override
    public void delete(Long id) { repository.deleteById(id); }

    @Override
    public List<Reserva> getByClienteId(Long clienteId) { return repository.findByClienteId(clienteId); }
}
