package com.springboot.Intro.IntroToSpringBoot.service;

import com.springboot.Intro.IntroToSpringBoot.CustomException.ResourceNotFoundException;
import com.springboot.Intro.IntroToSpringBoot.DTO.DepartmentDTO;
import com.springboot.Intro.IntroToSpringBoot.DTO.EmployeeDTO;
import com.springboot.Intro.IntroToSpringBoot.Entities.DepartmentEntity;
import com.springboot.Intro.IntroToSpringBoot.Entities.EmployeeEntity;
import com.springboot.Intro.IntroToSpringBoot.repositories.DepartmentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final ModelMapper modelMapper;
    public DepartmentService(DepartmentRepository departmentRepository,ModelMapper modelMapper)
    {
        this.departmentRepository=departmentRepository;
        this.modelMapper = modelMapper;
    }
    public DepartmentDTO getDepartmentById(Long id)
    {
        DepartmentEntity departmentEntity = departmentRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("There is no department with given id"+id));
                return  modelMapper.map(departmentEntity,DepartmentDTO.class);
    }
    public List<DepartmentDTO> getAllDepartment()
    {
        List<DepartmentEntity> departmentDTOList = departmentRepository.findAll();
       return  departmentDTOList.stream().map(department -> modelMapper.map(department,DepartmentDTO.class)).toList();
    }
    public DepartmentDTO createDepartment(DepartmentDTO departmentDTO)
    {
        DepartmentEntity departmentEntity = DepartmentEntity.builder()
                .title(departmentDTO.getTitle())
                .isActive(departmentDTO.isActive())
                .departmentLocation(departmentDTO.getDepartmentLocation())
                .departmentSupervisor(departmentDTO.getDepartmentSupervisor())
                .primeNumber(departmentDTO.getPrimeNumber())
                .totalEmployees(departmentDTO.getTotalEmployees())
                .totalStudents(departmentDTO.getTotalStudents())
                .createdAt(departmentDTO.getCreatedAt())
                .build();
        return modelMapper.map(departmentRepository.save(departmentEntity),DepartmentDTO.class);

    }
    public boolean deleteById(Long id)
    {
       isExistDepartmentById(id);
        departmentRepository.deleteById(id);
        return true;
    }

    private void isExistDepartmentById(Long deptId)
    {
        boolean isExists = departmentRepository.existsById(deptId);
        if(!isExists) throw new ResourceNotFoundException("No Dept exist with id:"+deptId);
    }
    public DepartmentDTO updateDepartmentDTO(Long id ,HashMap<String, Object> updatevalue)
    {

        isExistDepartmentById(id);
        DepartmentEntity departmentEntity = departmentRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("There is no department to update with given id:"+id));
        updatevalue.forEach((key,value)->{
            Field field = ReflectionUtils.findField(DepartmentEntity.class,key);
            if(field!=null)
            {
                field.setAccessible(true);
                ReflectionUtils.makeAccessible(field);
                ReflectionUtils.setField(field, departmentEntity, value);
            }

        });
        DepartmentEntity savedDepartment =   departmentRepository.save(departmentEntity);
        return modelMapper.map(savedDepartment,DepartmentDTO.class);
    }

}
