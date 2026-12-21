package com.heriberto.curso.springboot.app.springbootcrud.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Component;

@Component
public class RequiredMinValueValidation implements ConstraintValidator<MinValue, Integer> {

    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
        return (value != null && !(value <= 100));
    }
}
