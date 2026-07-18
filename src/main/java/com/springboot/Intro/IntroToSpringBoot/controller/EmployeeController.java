package com.springboot.Intro.IntroToSpringBoot.controller;

import com.springboot.Intro.IntroToSpringBoot.DTO.EmployeeDTO;
import com.springboot.Intro.IntroToSpringBoot.Entities.EmployeeEntity;
import com.springboot.Intro.IntroToSpringBoot.repositories.EmployeeRepository;
import com.springboot.Intro.IntroToSpringBoot.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {

    //PathVaribale
    @Autowired
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    //PathVariable
    @GetMapping(path = "/{employeeId}")
    private EmployeeDTO getEmployeeById(@PathVariable(name = "employeeId") long id )
    {
       return  employeeService.getEmployeeById(id);
    }

    //@RequestParam()
    @GetMapping
    private List<EmployeeDTO> getAllEmployees()
    {
        return  employeeService.getAllEmployees();
    }

    @PostMapping
    private EmployeeDTO createEmployeeDTO(@RequestBody EmployeeEntity employeeEntity)
    {
       return  employeeService.saveEmployee(employeeEntity);
    }



}
