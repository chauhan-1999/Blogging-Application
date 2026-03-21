package com.chauhan.blog.common.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;


public class SlugValidator implements ConstraintValidator<ValidSlug, String> {

    private static final String SLUG_REGEX = "^[a-z0-9]+(?:-[a-z0-9]+)*$";

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) return true; // use @NotBlank separately
        return value.matches(SLUG_REGEX);
    }
}
