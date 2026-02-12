package com.haldia.core.feature.dashboard.contracts.response;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class DashboardSummaryResponse {
    private long totalEmployees;
    private long totalDepartments;
    private long totalPresent;
    private long totalAbsent;
}
