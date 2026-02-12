package com.haldia.core.feature.leave.contracts.response;

import com.haldia.common.enums.LeaveStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class LeaveRequestResponse {
    private String id;
    private String employeeId;
    private String authId;
    private String employeeName;
    private LeaveStatus status;
    private String leaveType;
    private Double leavesApplied;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate createdDate;
    private String reason;
}
