package com.apicrudspringboot.demo.reservas.application.ports.in;

import java.util.List;
import java.util.Optional;

import com.apicrudspringboot.demo.reservas.domain.model.Reserva;

public interface ReservaServicePort {
    List<Reserva> getAll();
    Optional<Reserva> getById(Long id);
    Reserva create(Reserva reserva);
    void delete(Long id);
    List<Reserva> getByClienteId(Long clienteId);
}
