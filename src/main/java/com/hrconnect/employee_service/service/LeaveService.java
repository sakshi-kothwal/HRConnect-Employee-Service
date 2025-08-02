package com.hrconnect.employee_service.service;

import com.hrconnect.employee_service.model.LeaveRequest;

import java.util.List;

public interface LeaveService {
    LeaveRequest applyLeave(Long employeeId,LeaveRequest leaveRequest);
    List<LeaveRequest>getLeaveHistory(Long employeeId);
}
