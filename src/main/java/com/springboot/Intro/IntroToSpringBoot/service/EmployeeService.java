package com.springboot.Intro.IntroToSpringBoot.service;

import com.springboot.Intro.IntroToSpringBoot.DTO.EmployeeDTO;
import com.springboot.Intro.IntroToSpringBoot.Entities.EmployeeEntity;
import com.springboot.Intro.IntroToSpringBoot.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class EmployeeService {

    Logger logger = LoggerFactory.getLogger(EmployeeService.class);
    @Autowired
    private final  EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;
    public EmployeeService(EmployeeRepository employeeRepository,ModelMapper modelMapper)
    {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    public EmployeeDTO getEmployeeById(Long id)
    {
      return modelMapper.map(employeeRepository.findById(id).orElse(null),EmployeeDTO.class);

    }
    public List<EmployeeDTO> getAllEmployees()
    {
       List<EmployeeEntity> listOfEmployeeEntity = employeeRepository.findAll();
        return listOfEmployeeEntity.stream().map(entity -> modelMapper.map(entity,EmployeeDTO.class)).toList();

    }
    public EmployeeDTO saveEmployee(EmployeeEntity employeeEntity)
    {
        return modelMapper.map(employeeRepository.save(employeeEntity),EmployeeDTO.class);
    }
}
