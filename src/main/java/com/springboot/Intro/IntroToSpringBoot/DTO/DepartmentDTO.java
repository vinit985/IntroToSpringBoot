package com.springboot.Intro.IntroToSpringBoot.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.springboot.Intro.IntroToSpringBoot.customAnnotation.Password;
import com.springboot.Intro.IntroToSpringBoot.customAnnotation.PrimeNumber;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class DepartmentDTO {

    private Integer id;
    @NotBlank(message = "Title is mandatory")

    private String title;
    @NotBlank(message = "Department location is mandatory")
    @JsonProperty("departmentLocation")
    private String departmentLocation;
    @NotBlank(message = "Department supervisor is mandatory")
    private String departmentSupervisor;
    @Max(value = 50,message = "There cannot be more than 50 employees in one department")
    @Min(value = 10,message = "Minimum 10 employees are required to start department")
    private Integer totalEmployees;
    @Max(value = 100,message = "Maximum 100 students can be allotted to one department")
    @Min(value = 15,message = "Minimum 15 students required to start department and student allocation")
    private Integer totalStudents;
    @AssertTrue(message = "if department is active than only we can insert and save it")
    private boolean isActive;
    @NotNull(message = "This is mandatory to enter")
    @PrimeNumber
    private Integer primeNumber;
    @PastOrPresent(message = "Department creation date cannot be in future")
    private LocalDate createdAt;
    @Password
    private String password;
}
