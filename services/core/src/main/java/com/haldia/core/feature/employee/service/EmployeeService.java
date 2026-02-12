package com.haldia.core.feature.employee.service;

import com.haldia.common.dto.base.SearchDetailsRes;
import com.haldia.common.enums.ShiftAction;
import com.haldia.common.enums.ZoneAssignStatus;
import com.haldia.common.enums.ZoneInOutEvent;
import com.haldia.core.feature.employee.contracts.request.EmployeeAttendanceRequest;
import com.haldia.core.feature.employee.contracts.request.EmployeeOnBoardRequest;
import com.haldia.core.feature.employee.contracts.request.ZoneEventRequest;
import com.haldia.core.feature.employee.contracts.response.EmployeeAttendanceDetails;
import com.haldia.core.feature.employee.contracts.response.EmployeeResponse;
import com.haldia.core.feature.employee.contracts.response.SuperAdminEmployeeLocationDetailsViewResponse;
import com.haldia.core.feature.employee.contracts.response.SuperAdminLocationWiseEmployeeCountResponse;
import com.haldia.db.contracts.entities.user.EmployeeLocationReport;
import java.time.LocalDate;
import java.util.List;

public interface EmployeeService {

  EmployeeResponse onboardEmployee(EmployeeOnBoardRequest request);

  EmployeeResponse fetchByAuthId(String authId);

  SearchDetailsRes<EmployeeResponse> list(int page, int size, String query, String role);

  void mapZoneToEmployee(String employeeId, String zoneId, ZoneAssignStatus assignAction);

  EmployeeAttendanceDetails markAttendance(ShiftAction shiftAction, EmployeeAttendanceRequest employeeAttendance);

  EmployeeAttendanceDetails currentAttendance(String authId);

  void zoneInOuAction(ZoneInOutEvent action, ZoneEventRequest request);

  List<EmployeeLocationReport> locationReport(String authId, LocalDate startDate, LocalDate endDate);

  List<SuperAdminLocationWiseEmployeeCountResponse> superAdminView();


  List<SuperAdminEmployeeLocationDetailsViewResponse> superAdminDetailsView(String zoneId);
}
