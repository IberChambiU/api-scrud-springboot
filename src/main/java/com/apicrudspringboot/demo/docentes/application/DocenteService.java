package com.apicrudspringboot.demo.docentes.application;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.apicrudspringboot.demo.docentes.application.ports.in.DocenteServicePort;
import com.apicrudspringboot.demo.docentes.application.ports.out.DocenteRepositoryPort;
import com.apicrudspringboot.demo.docentes.domain.model.Docente;
import com.apicrudspringboot.demo.docentes.exception.DocenteNotFoundException;

@Service
public class DocenteService implements DocenteServicePort {
    private final DocenteRepositoryPort repository;

    public DocenteService(DocenteRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public List<Docente> getAllDocentes() {
        return repository.findAll();
    }

    @Override
    public Optional<Docente> getDocenteById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Docente createDocente(Docente newDocente) {
        return repository.save(newDocente);
    }

    @Override
    public Docente updateDocente(Long id, Docente docenteDetails) {
        Docente existing = repository.findById(id)
                .orElseThrow(() -> new DocenteNotFoundException(id));
        existing.setNombre(docenteDetails.getNombre());
        existing.setPaterno(docenteDetails.getPaterno());
        existing.setMaterno(docenteDetails.getMaterno());
        existing.setSalario(docenteDetails.getSalario());
        return repository.save(existing);
    }

    @Override
    public void deleteDocente(Long id) {
        if (!repository.existsById(id)) {
            throw new DocenteNotFoundException(id);
        }
        repository.deleteById(id);
    }
}
