package com.springboot.Intro.IntroToSpringBoot.controller;

import com.springboot.Intro.IntroToSpringBoot.CustomException.ResourceNotFoundException;
import com.springboot.Intro.IntroToSpringBoot.DTO.EmployeeDTO;
import com.springboot.Intro.IntroToSpringBoot.Entities.EmployeeEntity;
import com.springboot.Intro.IntroToSpringBoot.repositories.EmployeeRepository;
import com.springboot.Intro.IntroToSpringBoot.service.EmployeeService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {

    //PathVaribale
    @Autowired
    private final EmployeeService employeeService;
    Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    //PathVariable
    @GetMapping("/{employeeId}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(
            @PathVariable(name = "employeeId") long id) {

        EmployeeDTO employeeDTO =employeeService.getEmployeeById(id);
        return new ResponseEntity<>(employeeDTO,HttpStatus.OK);
    }
/*
    @ExceptionHandler(ResourceNotFoundException.class)
    private ResponseEntity<String> ResourceNotFoundException(ResourceNotFoundException resourceNotFoundException)
    {
        return new ResponseEntity<>(resourceNotFoundException.getMessage(),HttpStatus.NOT_FOUND);
    }*/


    //@RequestParam()
    @GetMapping
    private ResponseEntity<List<EmployeeDTO>> getAllEmployees()
    {
        return new ResponseEntity<>(employeeService.getAllEmployees(),HttpStatus.OK);
    }

    @PostMapping
    private ResponseEntity<EmployeeDTO> createEmployeeDTO( @Valid @RequestBody EmployeeDTO employeeDTO)
    {
       return  new ResponseEntity<>(employeeService.saveEmployee(employeeDTO),HttpStatus.CREATED);
    }

    @PutMapping(path = "/{employeeId}")
    private ResponseEntity<EmployeeDTO> updateEmployeeByID(@PathVariable("employeeId") Long employeeId,@RequestBody EmployeeDTO employeeDTO)
    {
      return  new ResponseEntity<>(employeeService.updateEmployeeById(employeeId,employeeDTO),HttpStatus.OK);
    }
    @DeleteMapping(path = "/{employeeId}")
    private ResponseEntity<HttpStatus> deleteEmployeeId(@PathVariable("employeeId") Long employeeId)
    {

        return  employeeService.deleteEmployeeById(employeeId) ?ResponseEntity.ok().body(HttpStatus.OK):ResponseEntity.notFound().build();
    }
    @PatchMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDTO> updatePartialEmployeeById(@PathVariable("employeeId") Long employeeId, @RequestBody HashMap<String,Object> updates)
    {
        return new ResponseEntity<>(employeeService.partialUpdateEmployeeById(employeeId,updates),HttpStatus.OK);
    }


}
