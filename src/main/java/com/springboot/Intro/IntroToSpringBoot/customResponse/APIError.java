package com.springboot.Intro.IntroToSpringBoot.customResponse;

import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.sql.Date;
import java.sql.Timestamp;

import java.util.List;

@Data
@Builder
public class APIError {

    private HttpStatus httpStatus;
    private String message;
    private List<String> subErrors;
}
