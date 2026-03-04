package com.jaanu.skill7.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jaanu.skill7.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}