package com.glenwood.employee_leave_management.service;


import com.glenwood.employee_leave_management.entity.LeaveRequest;
import com.glenwood.employee_leave_management.entity.LeaveStatus;
import com.glenwood.employee_leave_management.exception.ResourceNotFoundException;
import com.glenwood.employee_leave_management.exception.BusinessException;
import com.glenwood.employee_leave_management.repository.LeaveRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;


@Service
public class LeaveServiceImpl implements LeaveService {


    private final LeaveRepository leaveRepository;


    public LeaveServiceImpl(LeaveRepository leaveRepository) {
        this.leaveRepository = leaveRepository;
    }


    @Override
    public LeaveRequest applyLeave(LeaveRequest leaveRequest) {


        // Validate start date and end date
        if (leaveRequest.getStartDate()
                .isAfter(leaveRequest.getEndDate())) {

            throw new BusinessException(
                    "Leave start date cannot be after end date"
            );
        }


        // Check overlapping leave
        List<LeaveRequest> existingLeaves =
                leaveRepository.findByEmployeeId(
                        leaveRequest.getEmployeeId()
                );


        for (LeaveRequest existing : existingLeaves) {


            if (existing.getStatus() != LeaveStatus.CANCELLED) {


                boolean overlap =
                        !leaveRequest.getEndDate()
                                .isBefore(existing.getStartDate())
                                &&
                                !leaveRequest.getStartDate()
                                        .isAfter(existing.getEndDate());


                if (overlap) {

                    throw new BusinessException(
                            "Employee already has leave during this period"
                    );
                }
            }
        }


        leaveRequest.setStatus(LeaveStatus.PENDING);


        return leaveRepository.save(leaveRequest);
    }


    @Override
    public List<LeaveRequest> getAllLeaves() {

        return leaveRepository.findAll();
    }


    @Override
    public LeaveRequest getLeaveById(Long leaveId) {


        return leaveRepository.findById(leaveId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Leave not found with id : " + leaveId
                        )
                );
    }


    @Override
    public List<LeaveRequest> getLeavesByEmployeeId(Long employeeId) {


        return leaveRepository.findByEmployeeId(employeeId);
    }


    @Override
    public LeaveRequest approveLeave(Long leaveId) {


        LeaveRequest leave =
                getLeaveById(leaveId);


        if (leave.getStatus() == LeaveStatus.APPROVED) {

            throw new BusinessException(
                    "Leave is already approved"
            );
        }


        if (leave.getStatus() == LeaveStatus.CANCELLED) {

            throw new BusinessException(
                    "Cancelled leave cannot be approved"
            );
        }


        leave.setStatus(LeaveStatus.APPROVED);


        return leaveRepository.save(leave);
    }


    @Override
    public LeaveRequest rejectLeave(Long leaveId) {


        LeaveRequest leave =
                getLeaveById(leaveId);


        if (leave.getStatus() == LeaveStatus.REJECTED) {

            throw new BusinessException(
                    "Leave is already rejected"
            );
        }


        if (leave.getStatus() == LeaveStatus.CANCELLED) {

            throw new BusinessException(
                    "Cancelled leave cannot be rejected"
            );
        }


        leave.setStatus(LeaveStatus.REJECTED);


        return leaveRepository.save(leave);
    }


    @Override
    public LeaveRequest cancelLeave(Long leaveId) {


        LeaveRequest leave =
                getLeaveById(leaveId);


        if (leave.getStatus() != LeaveStatus.PENDING) {

            throw new BusinessException(
                    "Only pending leave can be cancelled"
            );
        }


        leave.setStatus(LeaveStatus.CANCELLED);


        return leaveRepository.save(leave);
    }

}