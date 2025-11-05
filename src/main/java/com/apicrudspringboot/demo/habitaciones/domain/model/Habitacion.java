package com.apicrudspringboot.demo.habitaciones.domain.model;

import java.math.BigDecimal;

public class Habitacion {
    private Long id;
    private String numero;
    private String tipo;
    private BigDecimal precioPorNoche;
    private boolean disponible = true;

    public Habitacion() {}

    public Habitacion(Long id, String numero, String tipo, BigDecimal precioPorNoche, boolean disponible) {
        this.id = id;
        this.numero = numero;
        this.tipo = tipo;
        this.precioPorNoche = precioPorNoche;
        this.disponible = disponible;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public BigDecimal getPrecioPorNoche() { return precioPorNoche; }
    public void setPrecioPorNoche(BigDecimal precioPorNoche) { this.precioPorNoche = precioPorNoche; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}
