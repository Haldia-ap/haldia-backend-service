package com.haldia.core.feature.tracking.service.impl;

import com.haldia.core.feature.tracking.contracts.request.AddEmployeeTrackLocationRequest;
import com.haldia.core.feature.tracking.contracts.response.EmployeeTrackLocationResponse;
import com.haldia.core.feature.employee.contracts.response.SuperAdminLocationWiseEmployeeCountResponse;
import com.haldia.core.feature.tracking.mapper.EmployeeTrackingMapper;
import com.haldia.core.feature.tracking.service.EmployeeTrackingService;
import com.haldia.db.contracts.entities.user.EmployeeTrackLocationEntity;
import com.haldia.db.contracts.interfaces.user.EmployeeTrackLocationRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DefEmployeeTrackingService implements EmployeeTrackingService {

  @Autowired
  private EmployeeTrackLocationRepository employeeTrackLocationRepository;

  @Autowired
  private EmployeeTrackingMapper mapper;
  @Override
  public void addEmployeeLocation(AddEmployeeTrackLocationRequest request) {
    // Implementation will be added late
    EmployeeTrackLocationEntity entity = new EmployeeTrackLocationEntity();
    entity.setEmployeeAuthId(request.getEmployeeAuthId());
    entity.setLatitude(request.getLatitude());
    entity.setLongitude(request.getLongitude());
    entity.setTrackedAt(LocalDateTime.now());
    entity.setZoneId(request.getZoneId());
    employeeTrackLocationRepository.save(entity);
  }

  @Override
  public List<EmployeeTrackLocationResponse> getEmployeeLocation(String employeeId, LocalDate startDate,
      LocalDate endDate) {
    List<EmployeeTrackLocationEntity> employeeAttendanceEntities =employeeTrackLocationRepository.findByEmployeeAuthIdAndTrackedAtBetween(
        employeeId,
        startDate.atStartOfDay(),
        endDate.plusDays(1).atStartOfDay()
    );
   List<EmployeeTrackLocationResponse> employeeTrackLocationResponses= mapper.fromEntityListToResponseList(employeeAttendanceEntities);
    return employeeTrackLocationResponses;
  }

}
