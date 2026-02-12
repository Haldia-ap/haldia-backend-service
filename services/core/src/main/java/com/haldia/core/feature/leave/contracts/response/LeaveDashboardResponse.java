package com.haldia.core.feature.leave.contracts.response;

import lombok.Data;

@Data
public class LeaveDashboardResponse {
    private long pendingRequests;
    private long approvedToday;
    private long rejectedToday;
    private long onLeaveToday;
    private long upcomingLeaves;
}
