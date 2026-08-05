package com.springboot.Intro.IntroToSpringBoot.Entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name ="employees")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class EmployeeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "empId")
    private Long employeeId;
    @Column(name= "emp_name")
    private String employeeName;
    @Column(name = "emp_email")
    private String employeeEmail;
    @Column(name = "emp_age")
    private Integer employeeAge;
    @Column(name = "emp_doj")
    @JsonProperty("employeeJoiningDate")
    private LocalDate employeeJoiningDate;
    @Column(name = "emp_status")
    @JsonProperty("isActive")
    private boolean Active;
    @JsonProperty("employeeContractEndDate")
    private LocalDate employeeContractEndDate;
    @JsonProperty("employeeSalary")
    private Double employeeSalary;
    @JsonProperty("employeeRole")
    private String employeeRole;

}
