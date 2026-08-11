package com.springboot.Intro.IntroToSpringBoot.customGlobalHandler;

import com.springboot.Intro.IntroToSpringBoot.CustomException.ResourceNotFoundException;
import com.springboot.Intro.IntroToSpringBoot.customResponse.APIError;
import com.springboot.Intro.IntroToSpringBoot.customResponse.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;



@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    private ResponseEntity<APIResponse> ResourceNotFoundException(ResourceNotFoundException resourceNotFoundException)
    {
        APIError apiError = APIError.builder()
                .httpStatus(HttpStatus.NOT_FOUND)
                .message(resourceNotFoundException.getMessage())
                .build();

        return createResponse(apiError);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    private ResponseEntity<APIResponse> customException(MethodArgumentNotValidException exception)
    {

      List<String> errors =  exception.getBindingResult().getAllErrors().stream().map(error->error.getDefaultMessage()).toList();
        APIError apiError = APIError.builder()
                .httpStatus(HttpStatus.BAD_REQUEST)
                .message("Incorrect input provided to create employee")
                .subErrors(errors)
                .build();

        return createResponse(apiError);
    }
    public ResponseEntity<APIResponse> createResponse(APIError apiError)
    {
        APIResponse apiResponse = APIResponse.builder().apiError(apiError).data(null).build();
        return  new ResponseEntity<>(apiResponse,apiResponse.getApiError().getHttpStatus());
    }


}
