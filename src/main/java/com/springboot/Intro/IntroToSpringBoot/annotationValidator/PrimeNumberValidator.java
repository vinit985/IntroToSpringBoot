package com.springboot.Intro.IntroToSpringBoot.annotationValidator;

import com.springboot.Intro.IntroToSpringBoot.customAnnotation.PrimeNumber;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PrimeNumberValidator implements ConstraintValidator<PrimeNumber,Integer> {
    @Override
    public boolean isValid(Integer integer, ConstraintValidatorContext constraintValidatorContext) {
        if(integer==null) return false;
        int num =(int) integer;
        int count = 0;
       for(int i=2;i<num/2;i++)
       {
          if(num%i==0) count++;
          if(count>1)
              return false;
       }
       return true;
    }
}
