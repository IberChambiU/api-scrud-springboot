package com.apicrudspringboot.demo.service;

import java.util.List;

import com.apicrudspringboot.demo.exception.DocenteNotFoundException;
import com.apicrudspringboot.demo.model.Docente;
import com.apicrudspringboot.demo.repository.DocenteRepository;

/**
 * Legacy service kept in-place for backwards compatibility. The active service
 * has been moved to `com.apicrudspringboot.demo.docentes.application.DocenteService`.
 * This class intentionally is not annotated as a @Service to avoid duplicate
 * bean registration.
 */
@Deprecated
public class DocenteService {
    private final DocenteRepository repository;

    public DocenteService(DocenteRepository repository) {
        this.repository = repository;
    }

    public List<Docente> getAllDocentes() {
        return repository.findAll();
    }

    public Docente getDocenteById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new DocenteNotFoundException(id));
    }

    public Docente createDocente(Docente newDocente) {
        return repository.save(newDocente);
    }

    public Docente updateDocente(Long id, Docente docenteDetails) {
        return repository.findById(id)
                .map(docente -> {
                    docente.setNombre(docenteDetails.getNombre());
                    docente.setPaterno(docenteDetails.getPaterno());
                    docente.setMaterno(docenteDetails.getMaterno());
                    docente.setSalario(docenteDetails.getSalario());
                    return repository.save(docente);
                })
                .orElseThrow(() -> new DocenteNotFoundException(id));
    }

    public void deleteDocente(Long id) {
        if (!repository.existsById(id)) {
            throw new DocenteNotFoundException(id);
        }
        repository.deleteById(id);
    }
}
