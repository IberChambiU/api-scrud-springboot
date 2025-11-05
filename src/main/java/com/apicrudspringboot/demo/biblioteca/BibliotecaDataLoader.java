package com.apicrudspringboot.demo.biblioteca;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.apicrudspringboot.demo.biblioteca.model.Libro;
import com.apicrudspringboot.demo.biblioteca.repository.LibroRepository;

@Component
public class BibliotecaDataLoader implements CommandLineRunner {

    private final LibroRepository libroRepository;

    public BibliotecaDataLoader(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (libroRepository.count() == 0) {
            libroRepository.save(new Libro("Cien Años de Soledad", "Gabriel García Márquez", "978-0307474728"));
            libroRepository.save(new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", "978-8491050283"));
            libroRepository.save(new Libro("El Principito", "Antoine de Saint-Exupéry", "978-0156012195"));
        }
    }
}
