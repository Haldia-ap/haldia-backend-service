package com.haldia.core.feature.dashboard.api;

import com.haldia.common.dto.base.ApiSuccessRes;
import com.haldia.core.feature.dashboard.contracts.response.DashboardSummaryResponse;
import com.haldia.core.feature.dashboard.contracts.response.ZoneDetailsViewResponse;
import com.haldia.core.feature.dashboard.service.DashboardService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@Slf4j
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/dashboard/summary")
    public ResponseEntity<ApiSuccessRes<DashboardSummaryResponse>> dashboardSummary() {
        log.info("Receive request register in controller");
        DashboardSummaryResponse response = dashboardService.dashboardSummary();
        return new ResponseEntity<>(ApiSuccessRes.<DashboardSummaryResponse>builder()
                .data(response)
                .build(), HttpStatus.OK);
    }


    @GetMapping("/dashboard/zone/{zone_id}/details_view")
    public ResponseEntity<ApiSuccessRes<List<ZoneDetailsViewResponse>>> zoneDetailsView(@PathVariable("zone_id") String zoneId) {
        List<ZoneDetailsViewResponse> response = dashboardService.zoneDetailsView(zoneId);
        return new ResponseEntity<>(
                ApiSuccessRes.<List<ZoneDetailsViewResponse>>builder()
                        .data(response)
                        .build(),
                HttpStatus.OK
        );

    }
}
