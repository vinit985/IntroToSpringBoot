package com.springboot.Intro.IntroToSpringBoot.service;

import com.springboot.Intro.IntroToSpringBoot.DTO.EmployeeDTO;
import com.springboot.Intro.IntroToSpringBoot.Entities.EmployeeEntity;
import com.springboot.Intro.IntroToSpringBoot.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import org.springframework.util.ReflectionUtils;
import org.springframework.web.bind.annotation.PathVariable;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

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
    public EmployeeDTO getEmployeeById(Long id) {

        EmployeeEntity employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        return modelMapper.map(employee, EmployeeDTO.class);
    }
    public List<EmployeeDTO> getAllEmployees()
    {
       List<EmployeeEntity> listOfEmployeeEntity = employeeRepository.findAll();
        return listOfEmployeeEntity.stream().map(entity -> modelMapper.map(entity,EmployeeDTO.class)).toList();

    }
    public EmployeeDTO saveEmployee(EmployeeDTO employeeDTO)
    {
        return modelMapper.map(employeeRepository.save(modelMapper.map(employeeDTO,EmployeeEntity.class)),EmployeeDTO.class);
    }
    public EmployeeDTO updateEmployeeById(Long id ,EmployeeDTO employeeDTO)
    {
        EmployeeEntity employeeEntityToSave =modelMapper.map(employeeDTO,EmployeeEntity.class);
        EmployeeEntity entityWithId = employeeRepository.save(employeeEntityToSave);
        return modelMapper.map(entityWithId,EmployeeDTO.class);
    }
    public boolean deleteEmployeeById(Long id)
    {
        boolean exists = isExistsById(id);
        if(!exists) {return false;}
         employeeRepository.deleteById(id);
        return true;

    }
    public boolean isExistsById(Long id)
    {
       return  employeeRepository.existsById(id);
    }
    public EmployeeDTO partialUpdateEmployeeById(Long id, HashMap<String,Object> updates)
    {
        boolean isExits = isExistsById(id);
        if(!isExits){ logger.info("There is no employee with given id"); return null;}
        EmployeeEntity employeeEntity = employeeRepository.findById(id).get();
        updates.forEach((field,value) -> {
            Field fieldToUpdate = ReflectionUtils.findField(EmployeeEntity.class,field);
            fieldToUpdate.setAccessible(true);
            ReflectionUtils.setField(fieldToUpdate,employeeEntity,value);
            logger.info("Updating field inside employee entity {}",value);
        });
        return modelMapper.map(employeeRepository.save(employeeEntity),EmployeeDTO.class);
    }

}
