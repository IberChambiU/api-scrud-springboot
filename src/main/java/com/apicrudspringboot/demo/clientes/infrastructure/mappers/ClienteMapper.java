package com.apicrudspringboot.demo.clientes.infrastructure.mappers;

import com.apicrudspringboot.demo.clientes.domain.model.Cliente;
import com.apicrudspringboot.demo.clientes.infrastructure.entities.ClienteEntity;

public class ClienteMapper {
    public static Cliente toModel(ClienteEntity e) {
        if (e == null) return null;
        return new Cliente(e.getId(), e.getNombre(), e.getEmail(), e.getTelefono());
    }

    public static ClienteEntity toEntity(Cliente c) {
        if (c == null) return null;
        ClienteEntity e = new ClienteEntity();
        e.setId(c.getId());
        e.setNombre(c.getNombre());
        e.setEmail(c.getEmail());
        e.setTelefono(c.getTelefono());
        return e;
    }
}
