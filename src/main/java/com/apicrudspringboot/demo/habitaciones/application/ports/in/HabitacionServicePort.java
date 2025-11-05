package com.apicrudspringboot.demo.habitaciones.application.ports.in;

import java.util.List;
import java.util.Optional;

import com.apicrudspringboot.demo.habitaciones.domain.model.Habitacion;

public interface HabitacionServicePort {
    List<Habitacion> getAll();
    Optional<Habitacion> getById(Long id);
    Habitacion create(Habitacion habitacion);
    Habitacion update(Long id, Habitacion habitacion);
    void delete(Long id);
    List<Habitacion> getDisponibles();
}
