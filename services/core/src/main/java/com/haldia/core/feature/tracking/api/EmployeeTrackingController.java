package com.haldia.core.feature.tracking.api;

import com.haldia.common.dto.base.ApiSuccessRes;
import com.haldia.common.dto.base.GenericApiResponse;
import com.haldia.core.feature.tracking.contracts.request.AddEmployeeTrackLocationRequest;
import com.haldia.core.feature.tracking.contracts.response.EmployeeTrackLocationResponse;
import com.haldia.core.feature.tracking.service.EmployeeTrackingService;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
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
@RequestMapping("/v1/employee-tracking")
public class EmployeeTrackingController {

  @Autowired
  private  EmployeeTrackingService employeeTrackingService;
  @PostMapping("/add-location")
  public ResponseEntity<ApiSuccessRes<GenericApiResponse>> addEmployeeLocation(@RequestBody @Valid AddEmployeeTrackLocationRequest request) {
      employeeTrackingService.addEmployeeLocation(request);
      return new ResponseEntity<>(
          ApiSuccessRes.<GenericApiResponse>builder()
              .data(GenericApiResponse.builder().message("Employee location added successfully").build())
              .build(),
          HttpStatus.OK
      );

  }

  @GetMapping("/{auth_id}/get-location")
  public ResponseEntity<ApiSuccessRes<List<EmployeeTrackLocationResponse>>> getEmployeeLocation(@PathVariable("auth_id") String employeeId,@RequestParam("start_date") LocalDate startDate,@RequestParam("end_date")  LocalDate endDate) {
      List<EmployeeTrackLocationResponse> response = employeeTrackingService.getEmployeeLocation(employeeId,startDate,endDate);
      return new ResponseEntity<>(
          ApiSuccessRes.<List<EmployeeTrackLocationResponse>>builder()
              .data(response)
              .build(),
          HttpStatus.OK
      );

  }

}
