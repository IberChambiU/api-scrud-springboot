package com.apicrudspringboot.demo.docentes.application.ports.in;

import java.util.List;
import java.util.Optional;

import com.apicrudspringboot.demo.docentes.domain.model.Docente;

public interface DocenteServicePort {
    Docente createDocente(Docente docente);
    Optional<Docente> getDocenteById(Long id);
    List<Docente> getAllDocentes();
    Docente updateDocente(Long id, Docente docente);
    void deleteDocente(Long id);
}
