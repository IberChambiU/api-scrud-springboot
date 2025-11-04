package com.apicrudspringboot.demo.docentes.infrastructure.handler;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.apicrudspringboot.demo.docentes.application.ports.in.DocenteServicePort;
import com.apicrudspringboot.demo.docentes.domain.model.Docente;
import com.apicrudspringboot.demo.security.RequirePaseto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v2/docentes")
public class DocenteController {
    private final DocenteServicePort docenteService;

    public DocenteController(DocenteServicePort docenteService) {
        this.docenteService = docenteService;
    }

    @GetMapping
    public List<Docente> getAllDocentes() {
        return docenteService.getAllDocentes();
    }

    @GetMapping("/{id}")
    public Docente getDocenteById(@PathVariable Long id) {
        return docenteService.getDocenteById(id).orElse(null);
    }

    @PostMapping
    @RequirePaseto
    public Docente createDocente(@Valid @RequestBody Docente newDocente) {
        return docenteService.createDocente(newDocente);
    }

    @PutMapping("/{id}")
    @RequirePaseto
    public Docente updateDocente(@Valid @RequestBody Docente docenteDetails, @PathVariable Long id) {
        return docenteService.updateDocente(id, docenteDetails);
    }

    @DeleteMapping("/{id}")
    @RequirePaseto
    public void deleteDocente(@PathVariable Long id) {
        docenteService.deleteDocente(id);
    }
}
