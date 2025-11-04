package com.apicrudspringboot.demo.docentes.infrastructure.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.apicrudspringboot.demo.docentes.application.ports.out.DocenteRepositoryPort;
import com.apicrudspringboot.demo.docentes.domain.model.Docente;

@Repository
public class DocenteRepositoryAdapter implements DocenteRepositoryPort {
    private final JpaDocenteRepository jpa;

    public DocenteRepositoryAdapter(JpaDocenteRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Docente save(Docente docente) {
        return jpa.save(docente);
    }

    @Override
    public Optional<Docente> findById(Long id) {
        return jpa.findById(id);
    }

    @Override
    public List<Docente> findAll() {
        return jpa.findAll();
    }

    @Override
    public void deleteById(Long id) {
        jpa.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return jpa.existsById(id);
    }
}
