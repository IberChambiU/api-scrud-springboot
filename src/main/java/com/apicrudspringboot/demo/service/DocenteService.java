package com.apicrudspringboot.demo.service;

import com.apicrudspringboot.demo.model.Docente;
import com.apicrudspringboot.demo.repository.DocenteRepository;
import com.apicrudspringboot.demo.exception.DocenteNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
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
