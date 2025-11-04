package com.apicrudspringboot.demo.model;

import java.util.Objects;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

/**
 * Legacy model kept for backward compatibility. The active entity has been
 * moved to `com.apicrudspringboot.demo.docentes.model.Docente` which is the
 * one registered as JPA @Entity. This legacy class intentionally does NOT
 * declare JPA annotations to avoid duplicate entity mapping.
 */
@Deprecated
public class Docente {
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El apellido paterno es obligatorio")
    private String paterno;

    private String materno;

    @Positive(message = "El salario debe ser positivo")
    private Double salario;

    public Docente() {}

    public Docente(String nombre, String paterno, String materno, Double salario) {
        this.nombre = nombre;
        this.paterno = paterno;
        this.materno = materno;
        this.salario = salario;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getPaterno() { return paterno; }
    public void setPaterno(String paterno) { this.paterno = paterno; }
    public String getMaterno() { return materno; }
    public void setMaterno(String materno) { this.materno = materno; }
    public Double getSalario() { return salario; }
    public void setSalario(Double salario) { this.salario = salario; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Docente)) return false;
        Docente docente = (Docente) o;
        return Objects.equals(id, docente.id) &&
                Objects.equals(nombre, docente.nombre) &&
                Objects.equals(paterno, docente.paterno) &&
                Objects.equals(materno, docente.materno) &&
                Objects.equals(salario, docente.salario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nombre, paterno, materno, salario);
    }

    @Override
    public String toString() {
        return "Docente{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", paterno='" + paterno + '\'' +
                ", materno='" + materno + '\'' +
                ", salario=" + salario +
                '}';
    }
}
