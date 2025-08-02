package com.hrconnect.employee_service.service.impl;

import com.hrconnect.employee_service.model.Employee;
import com.hrconnect.employee_service.repository.EmployeeRepository;
import com.hrconnect.employee_service.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Override
    public Employee createEmployee(Employee employee){
        return employeeRepository.save(employee);
    }
    @Override
    public Employee getEmployeeById(Long id){
        return employeeRepository.findById(id).orElse(null);
    }
    @Override
    public List<Employee> getAllActiveEmployee(){
        return employeeRepository.findAll()
                .stream()
                .filter(Employee::getIsActive)
                .toList();
    }
    @Override
    public  Employee updateEmployee(Long id,Employee updatedEmployee) {
        Employee existing = employeeRepository.findById(id).orElse(null);
        if (existing != null && existing.getIsActive()) {
            existing.setFirstName(updatedEmployee.getFirstName());
            existing.setLastName(updatedEmployee.getLastName());
            existing.setEmail(updatedEmployee.getEmail());
            existing.setPhoneNumber(updatedEmployee.getPhoneNumber());
            existing.setDepartment(updatedEmployee.getDepartment());
            existing.setDesignation(updatedEmployee.getDesignation());
            existing.setDateOfJoining(updatedEmployee.getDateOfJoining());
            return employeeRepository.save(existing);
        }
        return null;
    }

    @Override
    public void deleteEmployee(Long id){
        Employee existing=employeeRepository.findById(id).orElse(null);
        if(existing!=null &&existing.getIsActive()) {
            existing.setIsActive(false);
            employeeRepository.save(existing);
        }
    }

}
