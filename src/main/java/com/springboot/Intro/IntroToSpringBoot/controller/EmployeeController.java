package com.springboot.Intro.IntroToSpringBoot.controller;

import com.springboot.Intro.IntroToSpringBoot.DTO.EmployeeDTO;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {

    //PathVaribale
    @GetMapping(path = "/{employeeId}")
    private EmployeeDTO getEmployeeById(@PathVariable(name = "employeeId") long id )
    {
        return new EmployeeDTO(id,"Vinit","vinit@gmail.com", LocalDate.of(2024,12,1),true);
    }

    //@RequestParam()
    @GetMapping
    private EmployeeDTO getEmployeeByIdR(@RequestParam(name = "id",required = false) long id )
    {
        return new EmployeeDTO(id,"Vinit","vinit@gmail.com", LocalDate.of(2024,12,1),true);
    }

    @PostMapping
    private EmployeeDTO createEmployeeDTO(@RequestBody EmployeeDTO employeeDTO)
    {
        employeeDTO.setEmployeeId(1000L);
        return employeeDTO;
    }



}
