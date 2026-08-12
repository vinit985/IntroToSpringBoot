package com.springboot.Intro.IntroToSpringBoot.controller;

import com.springboot.Intro.IntroToSpringBoot.DTO.DepartmentDTO;
import com.springboot.Intro.IntroToSpringBoot.DTO.EmployeeDTO;
import com.springboot.Intro.IntroToSpringBoot.Entities.DepartmentEntity;
import com.springboot.Intro.IntroToSpringBoot.customResponse.APIResponse;
import com.springboot.Intro.IntroToSpringBoot.service.DepartmentService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ReflectionUtils;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping(path = "/departments")
public class DepartmentController {

    private final DepartmentService departmentService;
    public DepartmentController(DepartmentService departmentService)
    {
        this.departmentService=departmentService;
    }
    @GetMapping(path = "/{id}")
    private ResponseEntity<DepartmentDTO> getDepartmentById(@PathVariable("id") Long departmentId)
    {
         DepartmentDTO departmentDTO = departmentService.getDepartmentById(departmentId);
         return new ResponseEntity<>(departmentDTO, HttpStatus.OK);

    }
    @GetMapping()
    private ResponseEntity<List<DepartmentDTO>> getDepartmentById()
    {
        List<DepartmentDTO> departmentDTOList = departmentService.getAllDepartment();
        return new ResponseEntity<>(departmentDTOList,HttpStatus.OK);
    }
    @PostMapping()
    private ResponseEntity<DepartmentDTO> saveDepartment(@RequestBody @Valid DepartmentDTO departmentDTO)
    {
       DepartmentDTO savedDepartmentDTO = departmentService.createDepartment(departmentDTO);
       return new ResponseEntity<>(savedDepartmentDTO,HttpStatus.CREATED);
    }
    @DeleteMapping(path = "/{id}")
    private ResponseEntity<APIResponse> deleteById(@PathVariable("id")Long departmentId)
    {
       boolean value =  departmentService.deleteById(departmentId);
       APIResponse apiResponse = APIResponse.builder().apiError(null)
               .data("Department deleted successfully with id: "+departmentId)
               .localDateTime(LocalDateTime.now())
               .build();
       return new ResponseEntity<>(apiResponse,HttpStatus.OK);
    }
    @PutMapping(path = "/{id}")
    private ResponseEntity<DepartmentDTO> updateDepartmentDTIO(@PathVariable("id") Long id ,@RequestBody HashMap<String, Object> updatevalue)
    {
            return new ResponseEntity<>(departmentService.updateDepartmentDTO(id,updatevalue),HttpStatus.OK);

    }
}
