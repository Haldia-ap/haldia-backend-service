package com.haldia.core.feature.dashboard.service.impl;

import com.haldia.common.utils.AppUtils;
import com.haldia.core.feature.dashboard.contracts.response.DashboardSummaryResponse;
import com.haldia.core.feature.dashboard.contracts.response.ZoneDetailsViewResponse;
import com.haldia.core.feature.dashboard.service.DashboardService;
import com.haldia.core.feature.employee.contracts.response.SuperAdminEmployeeLocationDetailsViewResponse;
import com.haldia.db.contracts.entities.user.EmployeeEntity;
import com.haldia.db.contracts.entities.user.EmployeeZoneInOutDetails;
import com.haldia.db.contracts.interfaces.user.EmployeeRepository;
import com.haldia.db.contracts.interfaces.user.EmployeeZoneInOutDetailsRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DefDashboardService implements DashboardService {
    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private EmployeeZoneInOutDetailsRepository employeeZoneInOutDetailsRepository;


    @Override
    public DashboardSummaryResponse dashboardSummary() {
        long totalEmployee = employeeRepository.count();
        LocalDateTime startOfDay = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0).withNano(0);
        List<EmployeeZoneInOutDetails> byCheckInTime = employeeZoneInOutDetailsRepository.findByCheckInTime(startOfDay);
        long totalPresentEmployee = 0;
        if(AppUtils.isNotEmpty(byCheckInTime)) {
           totalPresentEmployee = byCheckInTime.size();
        }
        return DashboardSummaryResponse.builder()
                .totalEmployees(totalEmployee)
                .totalDepartments(12)
                .totalPresent(totalPresentEmployee)
                .totalAbsent(totalEmployee-totalPresentEmployee)
                .build();
    }

    @Override
    public List<ZoneDetailsViewResponse> zoneDetailsView(String zoneId) {
        LocalDateTime startDateTime = LocalDateTime.now().minusHours(72);
        List<EmployeeZoneInOutDetails> employeeZoneInOutDetails = employeeZoneInOutDetailsRepository.findByZoneIdAndCheckInTime(zoneId, startDateTime);
        if(AppUtils.isNotEmpty(employeeZoneInOutDetails)){
            List<ZoneDetailsViewResponse> responses = new ArrayList<>();
            List<ObjectId> employeeAuthIds = employeeZoneInOutDetails.stream()
                    .map(EmployeeZoneInOutDetails::getEmployeeAuthId)
                    .map(ObjectId::new)
                    .toList();
            Map<String, EmployeeEntity> employeeEntityMap = employeeRepository.findByAuthIds(employeeAuthIds)
                    .stream()
                    .collect(Collectors.toMap(employee -> employee.getAuthUser().getId(), employee -> employee, (e1, e2) -> e1));
            for(EmployeeZoneInOutDetails details : employeeZoneInOutDetails) {
                EmployeeEntity employeeEntity = employeeEntityMap.get(details.getEmployeeAuthId());
                if(employeeEntity != null) {
                    ZoneDetailsViewResponse response = new ZoneDetailsViewResponse();
                    response.setEmployeeAuthId(employeeEntity.getAuthUser().getId());
                    response.setEmployeeName(employeeEntity.getFirstName() + " " + employeeEntity.getLastName());
                    response.setInTime(details.getInTime());
                    response.setRole(employeeEntity.getAuthUser().getRole());
                    response.setLatitude(details.getLatitude());
                    response.setLongitude(details.getLongitude());
                    response.setEmployeeAuthId(employeeEntity.getAuthUser().getId());
                    response.setEmployeeId(employeeEntity.getAuthUser().getEmployeeId());
                    responses.add(response);
                }
            }
            return responses;
        }
        return List.of();
    }
}
