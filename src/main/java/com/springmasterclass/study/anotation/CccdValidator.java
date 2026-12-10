package com.springmasterclass.study.anotation;

import jakarta.validation.ConstraintValidator;

public class CccdValidator implements ConstraintValidator<Cccd, String> {
    @Override
    public boolean isValid(String value, jakarta.validation.ConstraintValidatorContext context) {
        if (value == null || value.isEmpty()) {
            return false;
        }
        // Kiểm tra định dạng CCCD (ví dụ: 12 chữ số)
        return value.matches("\\d{12}");
    }
}
