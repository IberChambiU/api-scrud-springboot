package com.apicrudspringboot.demo.habitaciones.application.ports.out;

import java.util.List;
import java.util.Optional;

import com.apicrudspringboot.demo.habitaciones.domain.model.Habitacion;

public interface HabitacionRepositoryPort {
    List<Habitacion> findAll();
    Optional<Habitacion> findById(Long id);
    Habitacion save(Habitacion habitacion);
    void deleteById(Long id);
    List<Habitacion> findDisponibles();
}
