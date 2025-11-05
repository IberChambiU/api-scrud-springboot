package com.apicrudspringboot.demo.reservas.infrastructure.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.apicrudspringboot.demo.reservas.infrastructure.entities.ReservaEntity;

@Repository
public interface JpaReservaRepository extends JpaRepository<ReservaEntity, Long> {
    List<ReservaEntity> findByClienteId(Long clienteId);
}
