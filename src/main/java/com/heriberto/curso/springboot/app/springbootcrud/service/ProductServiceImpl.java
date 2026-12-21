package com.heriberto.curso.springboot.app.springbootcrud.service;

import com.heriberto.curso.springboot.app.springbootcrud.entities.Product;
import com.heriberto.curso.springboot.app.springbootcrud.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;


    @Transactional(readOnly = true)
    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    @Transactional
    public Product save(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Optional<Product> update(Long id, Product product) {
        Optional<Product> productOptional = findById(id);
        if (productOptional.isPresent()) {
            Product prod = productOptional.orElseThrow();

            prod.setName(product.getName());
            prod.setPrice(product.getPrice());
            prod.setSku(product.getSku());
            prod.setDescription(product.getDescription());
            return Optional.of(productRepository.save(prod));
        }
        return productOptional;
    }

    @Override
    public Optional<Product> deleteById(Long id) {
        Optional<Product> productOptional = findById(id);
        productOptional.ifPresent(productRepository::delete);
        return productOptional;
    }

    @Transactional(readOnly = true)
    @Override
    public boolean existsBySku(String sku) {
        return productRepository.existsBySku(sku);
    }
}
