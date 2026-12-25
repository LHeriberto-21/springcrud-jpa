package com.heriberto.curso.springboot.app.springbootcrud.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = ExistByUsernameValidation.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ExistByUsername {

    String message() default "Ya existe en la base de datos. Use otro!";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
