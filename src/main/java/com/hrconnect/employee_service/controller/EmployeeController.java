package com.hrconnect.employee_service.controller;

import com.hrconnect.employee_service.model.Employee;
import com.hrconnect.employee_service.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeService.createEmployee(employee);
    }

    @GetMapping
    public List<Employee> getAllEmployees()
    {
        return employeeService.getAllActiveEmployee();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee>getEmployeeById(@PathVariable Long id){
        Employee employee=employeeService.getEmployeeById(id);
        if(employee!=null) {
            return ResponseEntity.ok(employee);
        }else{
            return ResponseEntity.notFound().build();
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee updatedEmployee){
       Employee updated=employeeService.updateEmployee(id,updatedEmployee);
       if(updated!=null) {
           return ResponseEntity.ok(updated);
       }else {
           return ResponseEntity.notFound().build();
       }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteEmployee(@PathVariable Long id){
        Employee existing=employeeService.getEmployeeById(id);
        if(existing!=null && existing.getIsActive()) {
            employeeService.deleteEmployee(id);
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.notFound().build();
        }
    }

}
