package com.springboot.Intro.IntroToSpringBoot.annotationValidator;

import com.springboot.Intro.IntroToSpringBoot.customAnnotation.Password;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordValidator implements ConstraintValidator<Password,String> {
    @Override
    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
        if(s==null) return false;
      String regEx= "^(?=.*[a-z])(?=.*[A-Z])(?=.*[^a-zA-Z0-9]).{10,}$";
        return s.matches(regEx);
    }
}
