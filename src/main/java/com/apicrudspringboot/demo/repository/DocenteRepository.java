package com.apicrudspringboot.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.apicrudspringboot.demo.model.Docente;

public interface DocenteRepository extends JpaRepository<Docente, Long> {
}
