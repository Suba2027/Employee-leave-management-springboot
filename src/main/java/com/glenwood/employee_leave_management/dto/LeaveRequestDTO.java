package com.glenwood.employee_leave_management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LeaveRequestDTO{

    @NotNull(message = "Employee ID is mandatory")
    private Long employeeId;

    @NotBlank(message = "Employee name is mandatory")
    private String employeeName;

    @NotBlank(message = "Leave type is mandatory")
    private String leaveType;

    @NotNull(message = "Start date is mandatory")
    private LocalDate startDate;

    @NotNull(message = "End date is mandatory")
    private LocalDate endDate;

    @NotBlank(message = "Reason is mandatory")
    private String reason;
}