package com.springboot.Intro.IntroToSpringBoot.annotationValidator;

import com.springboot.Intro.IntroToSpringBoot.customAnnotation.EmployeeRole;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class EmployeeRoleValidator implements ConstraintValidator<EmployeeRole,String> {
    @Override
    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
        if(s==null) return false;
        return s.equalsIgnoreCase("user") || s.equalsIgnoreCase("admin");
    }
}
