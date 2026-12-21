package com.heriberto.curso.springboot.app.springbootcrud.validators;

import com.heriberto.curso.springboot.app.springbootcrud.service.ProductService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

public class IsExistDbValidation implements ConstraintValidator<IsExistDb, String> {

    @Autowired
    private ProductService productService;

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (productService != null){
            return !productService.existsBySku(value);
        }
        return true;
    }
}
