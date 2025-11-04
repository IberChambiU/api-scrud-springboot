package com.apicrudspringboot.demo.docentes.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class DocenteNotFoundException extends RuntimeException {
    public DocenteNotFoundException(Long id) {
        super("No se encontró el docente con ID: " + id);
    }
}
