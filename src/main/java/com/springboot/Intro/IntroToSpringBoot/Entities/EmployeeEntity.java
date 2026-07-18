package com.springboot.Intro.IntroToSpringBoot.Entities;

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
    private int employeeAge;
    @Column(name = "emp_doj")
    private LocalDate employeeDOJ;
    @Column(name = "emp_status")
    private boolean isActive;


}
