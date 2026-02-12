package com.haldia.core.feature.employee.api;

import com.haldia.common.dto.base.ApiSuccessRes;
import com.haldia.common.dto.base.GenericApiResponse;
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
import com.haldia.core.feature.employee.service.EmployeeService;
import com.haldia.core.feature.employee.contracts.response.SuperAdminLocationWiseEmployeeCountResponse;
import com.haldia.db.contracts.entities.user.EmployeeLocationReport;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/v1/employee")
@Slf4j
public class EmployeeController {

  @Autowired
  private EmployeeService employeeService;

  @PostMapping("/onboard")
  public ResponseEntity<ApiSuccessRes<EmployeeResponse>> onboardEmployee(@RequestBody @Valid EmployeeOnBoardRequest request) {
    log.info("Receive request register in controller");
    EmployeeResponse response = employeeService.onboardEmployee(request);
    return new ResponseEntity<>(ApiSuccessRes.<EmployeeResponse>builder()
                                             .data(response)
                                             .build(), HttpStatus.OK);
  }

  @GetMapping("/{auth_id}")
  public ResponseEntity<ApiSuccessRes<EmployeeResponse>> fetchByAuthId(@PathVariable("auth_id") String authId) {
    log.info("Receive request register in controller");
    EmployeeResponse response = employeeService.fetchByAuthId(authId);
    return new ResponseEntity<>(ApiSuccessRes.<EmployeeResponse>builder()
                                             .data(response)
                                             .build(), HttpStatus.OK);
  }

  @GetMapping("/list")
  public ResponseEntity<ApiSuccessRes<SearchDetailsRes<EmployeeResponse>>> list(@RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "10") int size,@RequestParam(required = false) String query,@RequestParam(required = false) String role) {
    log.info("Receive request register in controller");
    SearchDetailsRes<EmployeeResponse> response = employeeService.list(page, size,query,role);
    return new ResponseEntity<>(ApiSuccessRes.<SearchDetailsRes<EmployeeResponse>>builder()
                                             .data(response)
                                             .build(), HttpStatus.OK);
  }

  @PostMapping("/zone/mapping/{action}")
  public ResponseEntity<ApiSuccessRes<GenericApiResponse>> mapZoneToEmployee(@PathVariable("action") ZoneAssignStatus assignAction,@RequestParam("authId") String authId,
      @RequestParam String zoneId) {
    log.info("Receive request register in controller authId {} zoneId {}",authId,zoneId);
    employeeService.mapZoneToEmployee(authId, zoneId,assignAction);
    GenericApiResponse response = GenericApiResponse.builder()
        .message("Zone mapped to employee successfully with action "+assignAction)
        .build();
    return new ResponseEntity<>(ApiSuccessRes.<GenericApiResponse>builder()
                                             .data(response)
                                             .build(), HttpStatus.OK);
  }

  @PostMapping("/{shiftAction}")
  public ResponseEntity<ApiSuccessRes<EmployeeAttendanceDetails>> markAttendance(@PathVariable("shiftAction")ShiftAction shiftAction,@RequestBody EmployeeAttendanceRequest employeeAttendance) {
    log.info("Receive request register in controller for shift action {}",shiftAction);
    EmployeeAttendanceDetails response = employeeService.markAttendance(shiftAction, employeeAttendance);
       return new ResponseEntity<>(ApiSuccessRes.<EmployeeAttendanceDetails>builder()
                                             .data(response)
                                             .build(), HttpStatus.OK);
  }
  @GetMapping("/{authId}/currentAttendance")
  public ResponseEntity<ApiSuccessRes<EmployeeAttendanceDetails>> currentAttendance(@PathVariable("authId") String authId) {
    log.info("Receive request register in controller");
    EmployeeAttendanceDetails response = employeeService.currentAttendance(authId);
    return new ResponseEntity<>(ApiSuccessRes.<EmployeeAttendanceDetails>builder()
                                             .data(response)
                                             .build(), HttpStatus.OK);
  }

  @PostMapping("/zone/{action}")
  public ResponseEntity<ApiSuccessRes<GenericApiResponse>> zoneInOuAction(@PathVariable("action") ZoneInOutEvent action,@RequestBody ZoneEventRequest request) {
    log.info("Receive request register in controller for zone action {}",action);
    employeeService.zoneInOuAction(action,request);
    GenericApiResponse response = GenericApiResponse.builder()
        .message("Zone "+action+" event recorded successfully")
        .build();
    return new ResponseEntity<>(ApiSuccessRes.<GenericApiResponse>builder()
                                             .data(response)
                                             .build(), HttpStatus.OK);
  }

  @GetMapping("/{authId}/location/report" )
  public ResponseEntity<ApiSuccessRes<List<EmployeeLocationReport>>> locationReport(@PathVariable("authId") String authId,@RequestParam("start_date")
      LocalDate startDate, @RequestParam("end_date") LocalDate endDate) {
    log.info("Receive request register in controller for attendance history of authId {}",authId);
    List<EmployeeLocationReport> response = employeeService.locationReport(authId, startDate, endDate);
    return new ResponseEntity<>(ApiSuccessRes.<List<EmployeeLocationReport>>builder()
                                             .data(response)
                                             .build(), HttpStatus.OK);
  }

  @GetMapping("/super_admin/view")
  public ResponseEntity<ApiSuccessRes<List<SuperAdminLocationWiseEmployeeCountResponse>>> superAdminView() {
    List<SuperAdminLocationWiseEmployeeCountResponse> response = employeeService.superAdminView();
    return new ResponseEntity<>(
        ApiSuccessRes.<List<SuperAdminLocationWiseEmployeeCountResponse>>builder()
                     .data(response)
                     .build(),
        HttpStatus.OK
    );

  }

  @GetMapping("/super_admin/{zone_id}/details_view")
  public ResponseEntity<ApiSuccessRes<List<SuperAdminEmployeeLocationDetailsViewResponse>>> superAdminDetailsView(@PathVariable("zone_id") String zoneId) {
    List<SuperAdminEmployeeLocationDetailsViewResponse> response = employeeService.superAdminDetailsView(zoneId);
    return new ResponseEntity<>(
        ApiSuccessRes.<List<SuperAdminEmployeeLocationDetailsViewResponse>>builder()
                     .data(response)
                     .build(),
        HttpStatus.OK
    );

  }


}
