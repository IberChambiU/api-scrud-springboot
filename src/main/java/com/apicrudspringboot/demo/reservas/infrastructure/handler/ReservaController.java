package com.apicrudspringboot.demo.reservas.infrastructure.handler;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.apicrudspringboot.demo.reservas.application.ports.in.ReservaServicePort;
import com.apicrudspringboot.demo.reservas.domain.model.Reserva;

@RestController
@RequestMapping("/api/v1/reservas")
public class ReservaController {

    private final ReservaServicePort service;

    public ReservaController(ReservaServicePort service) {
        this.service = service;
    }

    @GetMapping
    public List<Reserva> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Reserva> getById(@PathVariable Long id) {
        return service.getById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Reserva> create(@RequestBody Reserva reserva) {
        Reserva r = service.create(reserva);
        return ResponseEntity.created(URI.create("/api/v1/reservas/" + r.getId())).body(r);
    }

    @GetMapping("/cliente/{clienteId}")
    public List<Reserva> getByCliente(@PathVariable Long clienteId) { return service.getByClienteId(clienteId); }
}
