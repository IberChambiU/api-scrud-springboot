package com.apicrudspringboot.demo.docentes.application.ports.out;

import java.util.List;
import java.util.Optional;

import com.apicrudspringboot.demo.docentes.domain.model.Docente;

public interface DocenteRepositoryPort {
    Docente save(Docente docente);
    Optional<Docente> findById(Long id);
    List<Docente> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
}
