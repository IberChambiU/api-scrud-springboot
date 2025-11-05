package com.apicrudspringboot.demo.biblioteca.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.apicrudspringboot.demo.biblioteca.model.Libro;
import com.apicrudspringboot.demo.biblioteca.service.LibroService;

import jakarta.validation.Valid;

@Controller
@RequestMapping({"/biblioteca/libros", "/libros"})
public class LibroController {

    @Autowired
    private LibroService libroService;

    @GetMapping
    public String listarLibros(@RequestParam(value = "q", required = false) String q, Model model) {
        List<Libro> libros;
        if (q != null && !q.isBlank()) {
            libros = libroService.buscarPorTitulo(q);
            model.addAttribute("q", q);
        } else {
            libros = libroService.obtenerTodos();
        }
        model.addAttribute("libros", libros);
        return "biblioteca/libros/lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("libro", new Libro());
        return "biblioteca/libros/formulario";
    }

    @PostMapping("/guardar")
    public String guardarLibro(@Valid @ModelAttribute Libro libro, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "biblioteca/libros/formulario";
        }
        libroService.guardar(libro);
        return "redirect:/biblioteca/libros";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Libro libro = libroService.obtenerPorId(id).orElse(new Libro());
        model.addAttribute("libro", libro);
        return "biblioteca/libros/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarLibro(@PathVariable Long id) {
        libroService.eliminar(id);
        return "redirect:/biblioteca/libros";
    }
}
