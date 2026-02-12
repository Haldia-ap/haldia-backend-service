package com.haldia.core.feature.dashboard.service;

import com.haldia.core.feature.dashboard.contracts.response.DashboardSummaryResponse;
import com.haldia.core.feature.dashboard.contracts.response.ZoneDetailsViewResponse;

import java.util.List;

public interface DashboardService {
    DashboardSummaryResponse dashboardSummary();

    List<ZoneDetailsViewResponse> zoneDetailsView(String zoneId);
}
