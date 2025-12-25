package com.example.empmanagement.service;

import com.example.empmanagement.model.Employee;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    
    private List<Employee> empList = new ArrayList<>();

    public EmployeeService(){
        empList.add(new Employee(1, "Abc Def", "Developer"));
        empList.add(new Employee(2, "Ghi Jkl", "Developer"));
    }

    public List<Employee> getAllEmployees(){
        return empList;
    }

    public Employee getEmployeeById(int id){
        for(Employee emp : empList){
            if(emp.getId() == id){
                return emp;
            }
        }
        return null;
    }

    public void addEmployee(Employee emp){
        empList.add(emp);
    }

    public void removeEmployee(int id){
        for(int i=0; i<empList.size(); i++){
            if(empList.get(i).getId() == id){
                empList.remove(i);
                break;
            }
        }
    }

}
