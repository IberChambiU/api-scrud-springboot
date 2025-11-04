package com.apicrudspringboot.demo.controller;

import java.util.List;

import com.apicrudspringboot.demo.model.Docente;
import com.apicrudspringboot.demo.service.DocenteService;

import jakarta.validation.Valid;

/**
 * Legacy placeholder for the original controller. The real, active controller
 * has been moved to the feature package `com.apicrudspringboot.demo.docentes.handler`.
 *
 * This class intentionally does not have @RestController or request mappings
 * so it won't be registered by Spring. It remains in the repo to ease the
 * migration and preserve history.
 */
@Deprecated
public class DocenteController {
    private final DocenteService docenteService;

    public DocenteController(DocenteService docenteService) {
        this.docenteService = docenteService;
    }

    public List<Docente> getAllDocentes() {
        return docenteService.getAllDocentes();
    }

    public Docente getDocenteById(Long id) {
        return docenteService.getDocenteById(id);
    }

    public Docente createDocente(@Valid Docente newDocente) {
        return docenteService.createDocente(newDocente);
    }

    public Docente updateDocente(@Valid Docente docenteDetails, Long id) {
        return docenteService.updateDocente(id, docenteDetails);
    }

    public void deleteDocente(Long id) {
        docenteService.deleteDocente(id);
    }
}
