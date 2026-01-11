package com.homework.Department.annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD})
@Constraint(validatedBy = {CheckPassword.class})
public @interface PasswordValidator {
    String message() default "Password should contain 1.one uppercase letter 2.one lowercase letter 3.one special character 4.minimum of 10 characters";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
