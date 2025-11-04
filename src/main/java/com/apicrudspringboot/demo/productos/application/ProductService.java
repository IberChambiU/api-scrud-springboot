package com.apicrudspringboot.demo.productos.application;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.apicrudspringboot.demo.productos.application.ports.in.ProductServicePort;
import com.apicrudspringboot.demo.productos.application.ports.out.ProductRepositoryPort;
import com.apicrudspringboot.demo.productos.domain.model.Product;

@Service
@Transactional
public class ProductService implements ProductServicePort {
    private final ProductRepositoryPort repository;

    public ProductService(ProductRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public Product createProduct(Product product) {
        if (repository.findAll().stream().anyMatch(p -> p.getName().equalsIgnoreCase(product.getName()))) {
            throw new IllegalArgumentException("Product with this name already exists");
        }
        return repository.save(product);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> getProductById(Long id) {
        return repository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> getActiveProducts() {
        return repository.findByActiveTrue();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> searchProductsByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Search name cannot be empty");
        }
        return repository.findByNameContaining(name.trim());
    }

    @Override
    public Product updateProduct(Long id, Product productDetails) {
        Product existing = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + id));
        existing.update(productDetails.getName(), productDetails.getDescription(), productDetails.getPrice(), productDetails.getStock());
        return repository.save(existing);
    }

    @Override
    public void deleteProduct(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Product not found with id: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    public void activateProduct(Long id) {
        Product product = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + id));
        product.activate();
        repository.save(product);
    }

    @Override
    public void deactivateProduct(Long id) {
        Product product = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + id));
        product.deactivate();
        repository.save(product);
    }

    @Override
    public void increaseStock(Long id, Integer quantity) {
        Product product = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + id));
        product.increaseStock(quantity);
        repository.save(product);
    }

    @Override
    public void decreaseStock(Long id, Integer quantity) {
        Product product = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + id));
        product.decreaseStock(quantity);
        repository.save(product);
    }
}
