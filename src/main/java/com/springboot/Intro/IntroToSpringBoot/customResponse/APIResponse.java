package com.springboot.Intro.IntroToSpringBoot.customResponse;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
public class APIResponse<T> {


    private LocalDateTime localDateTime;
    private T data;
    private APIError apiError;

    public APIResponse()
    {
     this.localDateTime = LocalDateTime.now();
    }
    public APIResponse(T data)
    {
        this();
        this.data = data;
    }
    public APIResponse(APIError apiError)
    {
        this();
        this.apiError=apiError;
    }
}
