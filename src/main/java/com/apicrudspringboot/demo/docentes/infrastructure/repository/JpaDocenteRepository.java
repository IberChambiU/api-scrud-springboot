package com.apicrudspringboot.demo.docentes.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.apicrudspringboot.demo.docentes.domain.model.Docente;

@Repository
public interface JpaDocenteRepository extends JpaRepository<Docente, Long> {
}
