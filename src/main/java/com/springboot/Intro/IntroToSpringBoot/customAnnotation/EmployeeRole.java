package com.springboot.Intro.IntroToSpringBoot.customAnnotation;


import com.springboot.Intro.IntroToSpringBoot.annotationValidator.EmployeeRoleValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD,ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = EmployeeRoleValidator.class)
public @interface EmployeeRole {

    String message() default "{Employee role should be in admin or user .It can be any case}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
