package com.apicrudspringboot.demo.habitaciones.infrastructure.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.apicrudspringboot.demo.habitaciones.infrastructure.entities.HabitacionEntity;

@Repository
public interface JpaHabitacionRepository extends JpaRepository<HabitacionEntity, Long> {
    List<HabitacionEntity> findByDisponibleTrue();
}
