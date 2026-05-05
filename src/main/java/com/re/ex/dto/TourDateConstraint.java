package com.re.ex.dto;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = TourDateValidator.class)
public @interface TourDateConstraint {
    String message() default "Ngày kết thúc phải sau ngày khởi hành";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}

