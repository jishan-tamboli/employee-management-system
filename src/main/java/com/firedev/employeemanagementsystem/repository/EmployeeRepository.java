package com.firedev.employeemanagementsystem.repository;

import com.firedev.employeemanagementsystem.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee , Long> {


    List<Employee> findByDepartment(String department);


}
