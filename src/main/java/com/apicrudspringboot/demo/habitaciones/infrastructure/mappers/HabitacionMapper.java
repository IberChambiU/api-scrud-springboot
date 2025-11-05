package com.apicrudspringboot.demo.habitaciones.infrastructure.mappers;

import com.apicrudspringboot.demo.habitaciones.domain.model.Habitacion;
import com.apicrudspringboot.demo.habitaciones.infrastructure.entities.HabitacionEntity;

public class HabitacionMapper {
    public static Habitacion toModel(HabitacionEntity e) {
        if (e == null) return null;
        return new Habitacion(e.getId(), e.getNumero(), e.getTipo(), e.getPrecioPorNoche(), e.isDisponible());
    }

    public static HabitacionEntity toEntity(Habitacion h) {
        if (h == null) return null;
        HabitacionEntity e = new HabitacionEntity();
        e.setId(h.getId());
        e.setNumero(h.getNumero());
        e.setTipo(h.getTipo());
        e.setPrecioPorNoche(h.getPrecioPorNoche());
        e.setDisponible(h.isDisponible());
        return e;
    }
}
