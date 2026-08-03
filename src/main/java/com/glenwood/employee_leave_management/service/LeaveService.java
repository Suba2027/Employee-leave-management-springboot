package com.glenwood.employee_leave_management.service;


import com.glenwood.employee_leave_management.entity.LeaveRequest;

import java.util.List;


public interface LeaveService {


    LeaveRequest applyLeave(LeaveRequest leaveRequest);


    List<LeaveRequest> getAllLeaves();


    LeaveRequest getLeaveById(Long leaveId);


    List<LeaveRequest> getLeavesByEmployeeId(Long employeeId);


    LeaveRequest approveLeave(Long leaveId);


    LeaveRequest rejectLeave(Long leaveId);


    LeaveRequest cancelLeave(Long leaveId);


}