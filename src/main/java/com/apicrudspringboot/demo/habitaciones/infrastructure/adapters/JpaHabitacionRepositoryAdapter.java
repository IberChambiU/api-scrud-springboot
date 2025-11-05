package com.apicrudspringboot.demo.habitaciones.infrastructure.adapters;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.apicrudspringboot.demo.habitaciones.application.ports.out.HabitacionRepositoryPort;
import com.apicrudspringboot.demo.habitaciones.domain.model.Habitacion;
import com.apicrudspringboot.demo.habitaciones.infrastructure.entities.HabitacionEntity;
import com.apicrudspringboot.demo.habitaciones.infrastructure.mappers.HabitacionMapper;
import com.apicrudspringboot.demo.habitaciones.infrastructure.repositories.JpaHabitacionRepository;

@Component
public class JpaHabitacionRepositoryAdapter implements HabitacionRepositoryPort {

    private final JpaHabitacionRepository jpaRepo;

    public JpaHabitacionRepositoryAdapter(JpaHabitacionRepository jpaRepo) {
        this.jpaRepo = jpaRepo;
    }

    @Override
    public List<Habitacion> findAll() {
        return jpaRepo.findAll().stream().map(HabitacionMapper::toModel).collect(Collectors.toList());
    }

    @Override
    public Optional<Habitacion> findById(Long id) {
        return jpaRepo.findById(id).map(HabitacionMapper::toModel);
    }

    @Override
    public Habitacion save(Habitacion habitacion) {
        HabitacionEntity e = HabitacionMapper.toEntity(habitacion);
        e = jpaRepo.save(e);
        return HabitacionMapper.toModel(e);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepo.deleteById(id);
    }

    @Override
    public List<Habitacion> findDisponibles() {
        return jpaRepo.findByDisponibleTrue().stream().map(HabitacionMapper::toModel).collect(Collectors.toList());
    }
}
