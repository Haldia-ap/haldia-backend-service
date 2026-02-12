package com.haldia.core.feature.leave.contracts.request;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ApplyLeaveRequest {
    private String authId;
    private String leaveType;
    private Double leavesApplied;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
}
