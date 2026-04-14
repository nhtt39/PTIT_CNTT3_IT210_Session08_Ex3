package com.restaurant.ex3.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MultipleOfTenThousandValidator
        implements ConstraintValidator<MultipleOfTenThousand, Integer> {

    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {

        if (value == null) {
            return true;
        }

        if (value < 50000) {
            return false;
        }

        if (value % 10000 != 0) {
            return false;
        }

        return true;
    }
}