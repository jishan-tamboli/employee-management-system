package com.firedev.employeemanagementsystem.service;

import com.firedev.employeemanagementsystem.dto.EmployeeRequestDTO;
import com.firedev.employeemanagementsystem.dto.EmployeeResponseDTO;
import com.firedev.employeemanagementsystem.entity.Employee;
import com.firedev.employeemanagementsystem.exception.ResourceNotFoundException;
import com.firedev.employeemanagementsystem.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class EmployeeServiceImp implements EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeServiceImp(EmployeeRepository repository) {
        this.repository = repository;
    }

    private EmployeeResponseDTO mapToDTO(Employee emp) {
        EmployeeResponseDTO dto = new EmployeeResponseDTO();
        dto.setId(emp.getId());
        dto.setName(emp.getName());
        dto.setEmail(emp.getEmail());
        dto.setDepartment(emp.getDepartment());
        return dto;
    }

    private Employee mapToEntity(EmployeeRequestDTO dto){
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        return employee;
    }

    @Override
    public EmployeeResponseDTO addEmployee(EmployeeRequestDTO dto) {
        Employee employee = mapToEntity(dto);
        return mapToDTO(repository.save(employee));
    }

    @Override
    public List<EmployeeResponseDTO> getAllEmployees() {
        return repository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeResponseDTO getEmployeeById(Long id) {
       Employee emp = repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee not found"));
       return mapToDTO(emp);
    }

    @Override
    public EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO dto) {
       Employee employee = repository.findById(id).orElseThrow(()-> new RuntimeException("Employee not found "));
       employee.setName(dto.getName());
       employee.setEmail(dto.getEmail());
       employee.setDepartment(dto.getDepartment());
        return mapToDTO(repository.save(employee));
    }

    @Override
    public void deleteEmployee(Long id) {
    Employee emp = repository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee not found"));
       repository.delete(emp);
    }

    @Override
    public List<EmployeeResponseDTO> getByDepartment(String department) {
        return repository.findByDepartment(department)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
}
