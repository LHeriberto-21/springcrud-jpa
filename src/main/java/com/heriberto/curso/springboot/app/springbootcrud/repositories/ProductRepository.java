package com.heriberto.curso.springboot.app.springbootcrud.repositories;

import com.heriberto.curso.springboot.app.springbootcrud.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsBySku(String sku);
}
