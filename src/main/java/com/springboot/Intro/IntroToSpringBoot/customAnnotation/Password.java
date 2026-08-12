package com.springboot.Intro.IntroToSpringBoot.customAnnotation;

import com.springboot.Intro.IntroToSpringBoot.annotationValidator.PasswordValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.CONSTRUCTOR,ElementType.FIELD ,ElementType.METHOD})
@Constraint(validatedBy = PasswordValidator.class)
public @interface Password {
    String message() default "Password should be of minmum 10 characters including minimum one upper case,one lower case and minimum one special character";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
