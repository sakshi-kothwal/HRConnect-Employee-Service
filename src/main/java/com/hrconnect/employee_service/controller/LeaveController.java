package com.hrconnect.employee_service.controller;

import com.hrconnect.employee_service.model.LeaveRequest;
import com.hrconnect.employee_service.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
public class LeaveController {
    @Autowired
    private LeaveService leaveService;
    @PostMapping("/{employeeId}")
    public LeaveRequest applyLeave(@PathVariable Long employeeId, @RequestBody LeaveRequest leaveRequest){
        return leaveService.applyLeave(employeeId,leaveRequest);
    }
    @GetMapping("/{employeeId}")
    public List<LeaveRequest>getLeaveHistory(@PathVariable Long employeeId){
        return leaveService.getLeaveHistory(employeeId);
    }
}
