package com.apicrudspringboot.demo.reservas.infrastructure.mappers;

import com.apicrudspringboot.demo.reservas.domain.model.Reserva;
import com.apicrudspringboot.demo.reservas.infrastructure.entities.ReservaEntity;

public class ReservaMapper {
    public static Reserva toModel(ReservaEntity e) {
        if (e == null) return null;
        Reserva r = new Reserva();
        r.setId(e.getId());
        r.setClienteId(e.getClienteId());
        r.setHabitacionId(e.getHabitacionId());
        r.setFechaCheckIn(e.getFechaCheckIn());
        r.setFechaCheckOut(e.getFechaCheckOut());
        r.setTotal(e.getTotal());
        r.setEstado(e.getEstado());
        return r;
    }

    public static ReservaEntity toEntity(Reserva r) {
        if (r == null) return null;
        ReservaEntity e = new ReservaEntity();
        e.setId(r.getId());
        e.setClienteId(r.getClienteId());
        e.setHabitacionId(r.getHabitacionId());
        e.setFechaCheckIn(r.getFechaCheckIn());
        e.setFechaCheckOut(r.getFechaCheckOut());
        e.setTotal(r.getTotal());
        e.setEstado(r.getEstado());
        return e;
    }
}
