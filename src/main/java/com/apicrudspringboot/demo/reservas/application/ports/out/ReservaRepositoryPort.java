package com.apicrudspringboot.demo.reservas.application.ports.out;

import java.util.List;
import java.util.Optional;
import com.apicrudspringboot.demo.reservas.domain.model.Reserva;

public interface ReservaRepositoryPort {
    List<Reserva> findAll();
    Optional<Reserva> findById(Long id);
    Reserva save(Reserva reserva);
    void deleteById(Long id);
    List<Reserva> findByClienteId(Long clienteId);
}
