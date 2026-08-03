package com.glenwood.employee_leave_management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "leave_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LeaveRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long leaveId;

    @NotNull(message = "Employee ID is mandatory")
    @Column(nullable = false)
    private Long employeeId;

    @NotBlank(message = "Employee name is mandatory")
    @Column(nullable = false)
    private String employeeName;

    @NotBlank(message = "Leave type is mandatory")
    @Column(nullable = false)
    private String leaveType;

    @NotNull(message = "Start date is mandatory")
    @Column(nullable = false)
    private LocalDate startDate;

    @NotNull(message = "End date is mandatory")
    @Column(nullable = false)
    private LocalDate endDate;

    @NotBlank(message = "Reason is mandatory")
    @Column(nullable = false)
    private String reason;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LeaveStatus status = LeaveStatus.PENDING;
}