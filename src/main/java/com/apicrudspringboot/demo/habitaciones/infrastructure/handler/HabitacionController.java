package com.apicrudspringboot.demo.habitaciones.infrastructure.handler;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.apicrudspringboot.demo.habitaciones.application.ports.in.HabitacionServicePort;
import com.apicrudspringboot.demo.habitaciones.domain.model.Habitacion;

@RestController
@RequestMapping("/api/v1/habitaciones")
public class HabitacionController {

    private final HabitacionServicePort service;

    public HabitacionController(HabitacionServicePort service) {
        this.service = service;
    }

    @GetMapping
    public List<Habitacion> getAll() { return service.getAll(); }

    @GetMapping("/disponibles")
    public List<Habitacion> getDisponibles() { return service.getDisponibles(); }

    @GetMapping("/{id}")
    public ResponseEntity<Habitacion> getById(@PathVariable Long id) {
        return service.getById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Habitacion> create(@RequestBody Habitacion habitacion) {
        Habitacion h = service.create(habitacion);
        return ResponseEntity.created(URI.create("/api/v1/habitaciones/" + h.getId())).body(h);
    }

    @PutMapping("/{id}/disponibilidad")
    public ResponseEntity<Habitacion> updateDisponibilidad(@PathVariable Long id, @RequestParam boolean disponible) {
        Habitacion h = service.getById(id).orElse(null);
        if (h == null) return ResponseEntity.notFound().build();
        h.setDisponible(disponible);
        return ResponseEntity.ok(service.update(id, h));
    }
}
