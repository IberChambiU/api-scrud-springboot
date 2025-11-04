package com.apicrudspringboot.demo.productos.infrastructure.mappers;

import org.springframework.stereotype.Component;

import com.apicrudspringboot.demo.productos.domain.model.Product;
import com.apicrudspringboot.demo.productos.infrastructure.entities.ProductEntity;

@Component
public class ProductMapper {
    public ProductEntity toEntity(Product product) {
        if (product == null) return null;
        return new ProductEntity(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStock(),
                product.isActive(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }

    public Product toDomain(ProductEntity entity) {
        if (entity == null) return null;
        return new Product(
                entity.getId(),
                entity.getName(),
                entity.getDescription(),
                entity.getPrice(),
                entity.getStock(),
                entity.getActive(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
