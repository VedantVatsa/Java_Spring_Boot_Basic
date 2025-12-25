package com.example.empmanagement.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.empmanagement.model.Employee;
import com.example.empmanagement.service.EmployeeService;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    
    private final EmployeeService service;

    public EmployeeController(EmployeeService service){
        this.service = service;
    }

    @GetMapping
    public List<Employee> getAllEmployees(){
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public Employee getEmplyee(@PathVariable int id){
        return service.getEmployeeById(id);
    }

    @PostMapping
    public String addEmployee(@RequestBody Employee emp){
        service.addEmployee(emp);
        return "Employee added successfully";
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id){
        service.removeEmployee(id);
        return "Employee Deleted Successfully";
    }
}
