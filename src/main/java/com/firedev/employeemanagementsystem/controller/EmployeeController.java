package com.firedev.employeemanagementsystem.controller;

import com.firedev.employeemanagementsystem.dto.EmployeeRequestDTO;
import com.firedev.employeemanagementsystem.dto.EmployeeResponseDTO;
import com.firedev.employeemanagementsystem.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;


    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public EmployeeResponseDTO addEmployee(@Valid @RequestBody EmployeeRequestDTO dto){
        return  service.addEmployee(dto);
    }

    @GetMapping
    public List<EmployeeResponseDTO> getAllEmployee(){
        return  service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public  EmployeeResponseDTO getById(@PathVariable Long id){
        return service.getEmployeeById(id);
    }

    @PostMapping("/{id}")
    public  EmployeeResponseDTO update(@PathVariable Long id  ,
                                       @Valid @RequestBody EmployeeRequestDTO dto){
      return  service.updateEmployee(id , dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteEmployee(id);
        return "Employee deleted successfully";
    }
    @GetMapping("/search")
    public List<EmployeeResponseDTO> searchByDepartment(@RequestParam String department) {
        return service.getByDepartment(department);
    }
}
