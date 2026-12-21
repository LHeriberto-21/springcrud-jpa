package com.heriberto.curso.springboot.app.springbootcrud.entities;

import com.heriberto.curso.springboot.app.springbootcrud.validators.IsExistDb;
import com.heriberto.curso.springboot.app.springbootcrud.validators.IsRequired;
import com.heriberto.curso.springboot.app.springbootcrud.validators.MinValue;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @IsRequired(message = "{IsRequired.product.name}")
    @Size(min = 3, max = 20)
    private String name;

    @MinValue(message = "{Min.product.price.value.annotations}")
    @NotNull(message = "{NotNull.product.price}")
    private Integer price;


    @IsExistDb
    @IsRequired
    private String sku;

    @IsRequired
    private String description;

    public Product() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
