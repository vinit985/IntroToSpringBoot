package com.springboot.Intro.IntroToSpringBoot.DTO;


import java.time.LocalDate;

public class EmployeeDTO {

    private long employeeId;
    private String employeeName;
    private String employeeEmail;
    private LocalDate employeeJoiningDate;
    private Boolean isActive;

    public EmployeeDTO() {
    }

    public EmployeeDTO(long employeeId, String employeeName, String employeeEmail, LocalDate employeeJoiningDate, Boolean isActive) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.employeeEmail = employeeEmail;
        this.employeeJoiningDate = employeeJoiningDate;
        this.isActive = isActive;
    }

    public long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(long employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmployeeEmail() {
        return employeeEmail;
    }

    public void setEmployeeEmail(String employeeEmail) {
        this.employeeEmail = employeeEmail;
    }

    public LocalDate getEmployeeJoiningDate() {
        return employeeJoiningDate;
    }

    public void setEmployeeJoiningDate(LocalDate employeeJoiningDate) {
        this.employeeJoiningDate = employeeJoiningDate;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }
}
