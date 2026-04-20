package com.firedev.employeemanagementsystem.service;

import com.firedev.employeemanagementsystem.dto.EmployeeRequestDTO;
import com.firedev.employeemanagementsystem.dto.EmployeeResponseDTO;

import java.util.List;

public interface EmployeeService {
    EmployeeResponseDTO addEmployee(EmployeeRequestDTO dto);

    List<EmployeeResponseDTO> getAllEmployees();

    EmployeeResponseDTO getEmployeeById(Long id);

    EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO dto);

    void deleteEmployee(Long id);

    List<EmployeeResponseDTO> getByDepartment(String department);}
