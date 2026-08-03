package com.springboot.Intro.IntroToSpringBoot.DTO;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.springboot.Intro.IntroToSpringBoot.annotation.EmployeeRole;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {

    private Long employeeId;
  //  @NotEmpty(message = "This is required field")
    @Size(min = 3,max = 10,message = "Number of character in name should be between 3 and 10")
    @NotBlank(message = "This is required field")
    private String employeeName;
    @Email(message = "Email which you are giving should be in correct format")
    private String employeeEmail;
    @NotNull(message = "Enter age of employee")
    @Min(message = "Minimum age for an employee should be 18 not less then allowed", value = 18)
    @Max(value= 52,message = "Employee age should not be more then 52 to enroll")
    private Integer employeeAge;
    @Past(message = "Joining date of an employee cannot be in future or today")
    // @PastOrPresent
    private LocalDate employeeJoiningDate;
    @JsonProperty("isActive")
    @NotNull(message = "isActive is required")
    @AssertTrue(message = "Employee getting enrolled should be active")
    //@AssertFalse
    private Boolean Active;
    @Future(message = "Contract end date  should be in future")
    //@FutureOrPresent
    private LocalDate employeeContractEndDate;
    @Digits(integer = 6,fraction = 2,message = "Employee salary should be in form XXXXXX.XX")
    @DecimalMax(value = "999999.98",message = "Maximum salary should be 999999.98")
    @DecimalMin(value = "10000.00",message = "Maximum salary should be 100000.00")
    private Double employeeSalary;
    @NotBlank(message = "Employee role cannot be null")
   @EmployeeRole
    private String employeeRole;



}
