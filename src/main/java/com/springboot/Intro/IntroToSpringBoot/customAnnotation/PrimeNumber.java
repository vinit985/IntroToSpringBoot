package com.springboot.Intro.IntroToSpringBoot.customAnnotation;

import com.springboot.Intro.IntroToSpringBoot.annotationValidator.EmployeeRoleValidator;
import com.springboot.Intro.IntroToSpringBoot.annotationValidator.PrimeNumberValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PrimeNumberValidator.class)
@Target({ElementType.FIELD,ElementType.METHOD,ElementType.CONSTRUCTOR})
public @interface PrimeNumber {
    String message() default "Input should be prime number";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
