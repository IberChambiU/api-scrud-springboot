package com.apicrudspringboot.demo.reservas.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Reserva {
    private Long id;
    private Long clienteId;
    private Long habitacionId;
    private LocalDate fechaCheckIn;
    private LocalDate fechaCheckOut;
    private BigDecimal total;
    private String estado = "CONFIRMADA";

    public Reserva() {}

    public Reserva(Long id, Long clienteId, Long habitacionId, LocalDate fechaCheckIn, LocalDate fechaCheckOut) {
        this.id = id;
        this.clienteId = clienteId;
        this.habitacionId = habitacionId;
        this.fechaCheckIn = fechaCheckIn;
        this.fechaCheckOut = fechaCheckOut;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }
    public Long getHabitacionId() { return habitacionId; }
    public void setHabitacionId(Long habitacionId) { this.habitacionId = habitacionId; }
    public LocalDate getFechaCheckIn() { return fechaCheckIn; }
    public void setFechaCheckIn(LocalDate fechaCheckIn) { this.fechaCheckIn = fechaCheckIn; }
    public LocalDate getFechaCheckOut() { return fechaCheckOut; }
    public void setFechaCheckOut(LocalDate fechaCheckOut) { this.fechaCheckOut = fechaCheckOut; }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
