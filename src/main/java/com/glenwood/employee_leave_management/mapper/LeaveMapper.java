package com.glenwood.employee_leave_management.mapper;

import com.glenwood.employee_leave_management.dto.LeaveRequestDTO;
import com.glenwood.employee_leave_management.dto.LeaveResponseDTO;
import com.glenwood.employee_leave_management.entity.LeaveRequest;

public class LeaveMapper {
    // DTO to Entity
    public static LeaveRequest toEntity(LeaveRequestDTO dto){
        LeaveRequest leave = new LeaveRequest();

        leave.setEmployeeId(dto.getEmployeeId());
        leave.setEmployeeName(dto.getEmployeeName());
        leave.setLeaveType(dto.getLeaveType());
        leave.setStartDate(dto.getStartDate());
        leave.setEndDate(dto.getEndDate());
        leave.setReason(dto.getReason());

        return leave;
    }

    // Entity to Response DTO
    public static LeaveResponseDTO toDTO(LeaveRequest leave){

        LeaveResponseDTO dto = new LeaveResponseDTO();

        dto.setLeaveId(leave.getLeaveId());
        dto.setEmployeeId(leave.getEmployeeId());
        dto.setEmployeeName(leave.getEmployeeName());
        dto.setLeaveType(leave.getLeaveType());
        dto.setStartDate(leave.getStartDate());
        dto.setEndDate(leave.getEndDate());
        dto.setReason(leave.getReason());
        dto.setStatus(leave.getStatus());

        return dto;
    }
}