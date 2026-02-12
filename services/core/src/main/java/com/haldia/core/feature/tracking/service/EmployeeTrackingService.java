package com.haldia.core.feature.tracking.service;

import com.haldia.core.feature.tracking.contracts.request.AddEmployeeTrackLocationRequest;
import com.haldia.core.feature.tracking.contracts.response.EmployeeTrackLocationResponse;
import com.haldia.core.feature.employee.contracts.response.SuperAdminLocationWiseEmployeeCountResponse;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public interface EmployeeTrackingService {

  void addEmployeeLocation(AddEmployeeTrackLocationRequest request);

  List<EmployeeTrackLocationResponse> getEmployeeLocation(String employeeId, LocalDate startDate, LocalDate endDate);

}
