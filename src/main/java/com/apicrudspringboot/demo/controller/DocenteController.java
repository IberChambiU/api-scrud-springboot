package com.apicrudspringboot.demo.controller;

import com.apicrudspringboot.demo.model.Docente;
import com.apicrudspringboot.demo.service.DocenteService;
import jakarta.validation.Valid;
import com.apicrudspringboot.demo.security.RequirePaseto;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/docentes")
public class DocenteController {
    private final DocenteService docenteService;

    public DocenteController(DocenteService docenteService) {
        this.docenteService = docenteService;
    }

    @GetMapping
    public List<Docente> getAllDocentes() {
        return docenteService.getAllDocentes();
    }

    @GetMapping("/{id}")
    public Docente getDocenteById(@PathVariable Long id) {
        return docenteService.getDocenteById(id);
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
