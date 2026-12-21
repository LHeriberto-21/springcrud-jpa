package com.heriberto.curso.springboot.app.springbootcrud.validators;

import com.heriberto.curso.springboot.app.springbootcrud.entities.Product;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;


@Component
public class ProductValidator implements Validator {

    @Override
    public boolean supports(@NonNull Class<?> clazz) {
        return Product.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(@NonNull Object target, @NonNull Errors errors) {
        Product product = (Product) target;
        /// TODO: Primera forma

        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "name", null, "{NotEmpty.product.name}");
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "description", null, "NotEmpty.product.description");
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "price", null, "NotNull.product.price");
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "price", null, "Min.product.price.value");

        /// TODO: Segunda forma

        // validar el nombre
//        if (product.getName() == null || product.getName().isBlank()) {
//            errors.rejectValue("name", "NotEmpty.product.name");
//        }
//
//
//        // validar la description
//        if (product.getDescription() == null || product.getDescription().isBlank()) {
//            errors.rejectValue("description", "NotEmpty.product.description");
//        }
//
//        // validar el precio
//        if (product.getPrice() == null) {
//            errors.rejectValue("price", "NotNull.product.price");
//        } else if (product.getPrice() < 100) {
//            errors.rejectValue("price", "Min.product.price.value");
//        }


    }
}
