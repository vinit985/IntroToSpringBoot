package com.springboot.Intro.IntroToSpringBoot.annotationValidator;

import com.springboot.Intro.IntroToSpringBoot.annotation.EmployeeRole;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class EmployeeRoleValidator implements ConstraintValidator<EmployeeRole,String> {
    @Override
    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
        return s.equalsIgnoreCase("user") || s.equalsIgnoreCase("admin");
    }
}
