package com.re.ex.dto;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class TourDateValidator implements ConstraintValidator<TourDateConstraint, TourDto> {
    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {
        if (dto.getStartDate() == null || dto.getEndDate() == null) return true;
        return dto.getEndDate().isAfter(dto.getStartDate());
    }
}