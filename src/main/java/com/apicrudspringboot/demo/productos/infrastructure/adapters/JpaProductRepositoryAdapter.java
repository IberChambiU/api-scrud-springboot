package com.apicrudspringboot.demo.productos.infrastructure.adapters;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.apicrudspringboot.demo.productos.application.ports.out.ProductRepositoryPort;
import com.apicrudspringboot.demo.productos.domain.model.Product;
import com.apicrudspringboot.demo.productos.infrastructure.entities.ProductEntity;
import com.apicrudspringboot.demo.productos.infrastructure.mappers.ProductMapper;
import com.apicrudspringboot.demo.productos.infrastructure.repositories.JpaProductRepository;

@Repository
public class JpaProductRepositoryAdapter implements ProductRepositoryPort {
    private final JpaProductRepository jpa;
    private final ProductMapper mapper;

    public JpaProductRepositoryAdapter(JpaProductRepository jpa, ProductMapper mapper) {
        this.jpa = jpa;
        this.mapper = mapper;
    }

    @Override
    public Product save(Product product) {
        ProductEntity entity = mapper.toEntity(product);
        ProductEntity saved = jpa.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Product> findById(Long id) {
        return jpa.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Product> findAll() {
        return jpa.findAll().stream().map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public List<Product> findByActiveTrue() {
        return jpa.findByActiveTrue().stream().map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public List<Product> findByNameContaining(String name) {
        return jpa.findByNameContainingIgnoreCase(name).stream().map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        jpa.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return jpa.existsById(id);
    }
}
