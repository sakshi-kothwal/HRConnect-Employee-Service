package com.hrconnect.employee_service.service.impl;

import com.hrconnect.employee_service.model.Employee;
import com.hrconnect.employee_service.model.LeaveRequest;
import com.hrconnect.employee_service.repository.EmployeeRepository;
import com.hrconnect.employee_service.repository.LeaveRequestRepository;
import com.hrconnect.employee_service.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class LeaveServiceImpl implements LeaveService {
    @Autowired
    private LeaveRequestRepository leaveRequestRepository;
    @Autowired
    private EmployeeRepository employeeRepository;
    @Override
    public LeaveRequest applyLeave(Long employeeId, LeaveRequest leaveRequest) {
        Employee employee = employeeRepository.findById(employeeId).orElse(null);
        if (employee != null && Boolean.TRUE.equals(employee.getIsActive())) {
            leaveRequest.setEmployee(employee);
            return leaveRequestRepository.save(leaveRequest);
        }
        return null;
    }
    @Override
    public List<LeaveRequest> getLeaveHistory(Long employeeId) {
        return leaveRequestRepository.findByEmployeeId(employeeId);
    }
}
