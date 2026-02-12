package com.haldia.core.feature.leave.contracts.response;

import com.haldia.common.enums.LeaveStatus;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class LeaveRequestDetailsResponse {
    private String id;
    private String employeeId;
    private String employeeName;
    private String leaveType;
    private Double totalLeaves;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
    private LeaveStatus status;
    private List<LeaveBalance> leaveBalances;
    private List<LeaveHistory> leaveHistories;

    @Data
    public static class LeaveBalance {
       private String leaveType;
         private Double availableLeaves;
    }

    @Data
    public static class LeaveHistory {
        private String id;
        private String leaveType;
        private Double leavesApplied;
        private String startDate;
        private String endDate;
        private String reason;
        private String status;
    }
}
