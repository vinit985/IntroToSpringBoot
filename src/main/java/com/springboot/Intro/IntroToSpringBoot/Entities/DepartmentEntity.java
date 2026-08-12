package com.springboot.Intro.IntroToSpringBoot.Entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
@Data
@Entity
@Table(name = "employee_entity")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DepartmentEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;
    @JsonProperty("departmentLocation")
    private String departmentLocation;
    private String departmentSupervisor;
    private Integer totalEmployees;
    private Integer totalStudents;
    private boolean isActive;
    private Integer primeNumber;
    private LocalDate createdAt;
    private String password;
}
