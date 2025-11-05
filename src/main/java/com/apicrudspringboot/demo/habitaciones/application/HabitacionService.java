package com.apicrudspringboot.demo.habitaciones.application;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.apicrudspringboot.demo.habitaciones.application.ports.in.HabitacionServicePort;
import com.apicrudspringboot.demo.habitaciones.application.ports.out.HabitacionRepositoryPort;
import com.apicrudspringboot.demo.habitaciones.domain.model.Habitacion;

@Service
public class HabitacionService implements HabitacionServicePort {

    private final HabitacionRepositoryPort repository;

    public HabitacionService(HabitacionRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public List<Habitacion> getAll() { return repository.findAll(); }

    @Override
    public Optional<Habitacion> getById(Long id) { return repository.findById(id); }

    @Override
    public Habitacion create(Habitacion habitacion) { return repository.save(habitacion); }

    @Override
    public Habitacion update(Long id, Habitacion habitacion) { habitacion.setId(id); return repository.save(habitacion); }

    @Override
    public void delete(Long id) { repository.deleteById(id); }

    @Override
    public List<Habitacion> getDisponibles() { return repository.findDisponibles(); }
}
