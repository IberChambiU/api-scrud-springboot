package com.apicrudspringboot.demo.productos.application.ports.in;

import java.util.List;
import java.util.Optional;

import com.apicrudspringboot.demo.productos.domain.model.Product;

public interface ProductServicePort {
    Product createProduct(Product product);
    Optional<Product> getProductById(Long id);
    List<Product> getAllProducts();
    List<Product> getActiveProducts();
    List<Product> searchProductsByName(String name);
    Product updateProduct(Long id, Product product);
    void deleteProduct(Long id);
    void activateProduct(Long id);
    void deactivateProduct(Long id);
    void increaseStock(Long id, Integer quantity);
    void decreaseStock(Long id, Integer quantity);
}
