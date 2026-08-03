package com.glenwood.employee_leave_management.controller;

import com.glenwood.employee_leave_management.dto.LeaveRequestDTO;
import com.glenwood.employee_leave_management.dto.LeaveResponseDTO;
import com.glenwood.employee_leave_management.entity.LeaveRequest;
import com.glenwood.employee_leave_management.mapper.LeaveMapper;
import com.glenwood.employee_leave_management.service.LeaveService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leaves")
public class LeaveController {
    private final LeaveService leaveService;
    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }
    // Apply leave
    @PostMapping
    public ResponseEntity<LeaveResponseDTO> applyLeave(
            @Valid @RequestBody LeaveRequestDTO requestDTO
    ){
        LeaveRequest leaveRequest = LeaveMapper.toEntity(requestDTO);
        LeaveRequest savedLeave = leaveService.applyLeave(leaveRequest);
        return new ResponseEntity<>(LeaveMapper.toDTO(savedLeave), HttpStatus.CREATED);
    }

    // View all leaves
    @GetMapping
    public ResponseEntity<List<LeaveResponseDTO>> getAllLeaves(){
        List<LeaveResponseDTO> leaves = leaveService.getAllLeaves().stream().map(LeaveMapper::toDTO).toList();
        return ResponseEntity.ok(leaves);
    }

    // View leave by id
    @GetMapping("/{id}")
    public ResponseEntity<LeaveResponseDTO> getLeaveById(
            @PathVariable Long id
    ){
        LeaveRequest leave = leaveService.getLeaveById(id);
        return ResponseEntity.ok(LeaveMapper.toDTO(leave));
    }

    // View employee leaves
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<LeaveResponseDTO>> getLeavesByEmployee(
            @PathVariable Long employeeId
    ){
        List<LeaveResponseDTO> leaves = leaveService.getLeavesByEmployeeId(employeeId).stream().map(LeaveMapper::toDTO).toList();
        return ResponseEntity.ok(leaves);
    }

    // Approve leave
    @PutMapping("/{id}/approve")
    public ResponseEntity<LeaveResponseDTO> approveLeave(
            @PathVariable Long id
    ){
        LeaveRequest leave = leaveService.approveLeave(id);
        return ResponseEntity.ok(LeaveMapper.toDTO(leave));
    }

    // Reject leave
    @PutMapping("/{id}/reject")
    public ResponseEntity<LeaveResponseDTO> rejectLeave(
            @PathVariable Long id
    ){
        LeaveRequest leave = leaveService.rejectLeave(id);
        return ResponseEntity.ok(LeaveMapper.toDTO(leave));
    }

    // Cancel leave
    @PutMapping("/{id}/cancel")
    public ResponseEntity<LeaveResponseDTO> cancelLeave(
            @PathVariable Long id
    ){
        LeaveRequest leave = leaveService.cancelLeave(id);
        return ResponseEntity.ok(LeaveMapper.toDTO(leave));
    }
}