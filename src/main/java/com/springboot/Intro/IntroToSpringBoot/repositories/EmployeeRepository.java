package com.springboot.Intro.IntroToSpringBoot.repositories;

import com.springboot.Intro.IntroToSpringBoot.Entities.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {
}
