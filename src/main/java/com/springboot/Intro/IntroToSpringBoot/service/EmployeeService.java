package com.springboot.Intro.IntroToSpringBoot.service;

import com.springboot.Intro.IntroToSpringBoot.CustomException.ResourceNotFoundException;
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
import java.time.LocalDate;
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

    /*    EmployeeEntity employeeEntity = employeeRepository.findById(id).orElse(null);
        if(employeeEntity ==null) return null;*/
        EmployeeEntity employeeEntity = employeeRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee doesn't exist with id:"+id));
        return modelMapper.map(employeeEntity,EmployeeDTO.class);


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
       EmployeeEntity employeeEntity = employeeRepository.findById(id).orElse(null);
       if(employeeEntity == null) throw new ResourceNotFoundException("Employee not found with id:"+id);
       EmployeeEntity employeeEntity1 =   EmployeeEntity.builder()
               .employeeName(employeeDTO.getEmployeeName())
               .employeeEmail(employeeDTO.getEmployeeEmail())
               .employeeAge(employeeDTO.getEmployeeAge())
               .employeeSalary(employeeDTO.getEmployeeSalary())
               .employeeRole(employeeDTO.getEmployeeRole())
               .employeeJoiningDate(employeeDTO.getEmployeeJoiningDate())
               .employeeContractEndDate(employeeDTO.getEmployeeContractEndDate())
               .Active(employeeDTO.getActive())
               .build();
        EmployeeEntity employeeEntity2 = employeeRepository.save(employeeEntity1);

        return modelMapper.map(employeeEntity2,EmployeeDTO.class);
    }
    public boolean deleteEmployeeById(Long id)
    {
            isExistsById(id);
             employeeRepository.deleteById(id);
             return true;


    }
    public void isExistsById(Long id)
    {
       boolean isExist = employeeRepository.existsById(id);
       if(!isExist) throw new ResourceNotFoundException("Employee not found with give id "+id);
    }
    public EmployeeDTO partialUpdateEmployeeById(Long id, HashMap<String,Object> updates)
    {
       isExistsById(id);
        EmployeeEntity employeeEntity = employeeRepository.findById(id).get();
        updates.forEach((key, value) -> {

            Field field = ReflectionUtils.findField(EmployeeEntity.class, key);

            if (field != null) {
                field.setAccessible(true);

                if (field.getType().equals(LocalDate.class) && value instanceof String) {
                    value = LocalDate.parse((String) value);
                }

                ReflectionUtils.setField(field, employeeEntity, value);
            }
        });
        return modelMapper.map(employeeRepository.save(employeeEntity),EmployeeDTO.class);
    }

}
