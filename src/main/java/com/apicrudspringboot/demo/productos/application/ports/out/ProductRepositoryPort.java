package com.apicrudspringboot.demo.productos.application.ports.out;

import java.util.List;
import java.util.Optional;

import com.apicrudspringboot.demo.productos.domain.model.Product;

public interface ProductRepositoryPort {
    Product save(Product product);
    Optional<Product> findById(Long id);
    List<Product> findAll();
    List<Product> findByActiveTrue();
    List<Product> findByNameContaining(String name);
    void deleteById(Long id);
    boolean existsById(Long id);
}
