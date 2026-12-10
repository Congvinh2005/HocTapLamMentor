package com.springmasterclass.study.anotation;

import jakarta.validation.Constraint;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = CccdValidator.class)
public @interface Cccd {

    String message() default "Số CCCD không hợp lệ";

    Class<?>[] groups() default {};

    Class<?>[] payload() default {};
}
