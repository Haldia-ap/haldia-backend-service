package com.haldia.core.feature.leave.api;

import com.haldia.common.dto.base.ApiSuccessRes;
import com.haldia.common.dto.base.SearchDetailsRes;
import com.haldia.common.enums.LeaveStatus;
import com.haldia.core.feature.leave.contracts.request.ApplyLeaveRequest;
import com.haldia.core.feature.leave.contracts.request.UpdateLeaveStatusRequest;
import com.haldia.core.feature.leave.contracts.response.LeaveDashboardResponse;
import com.haldia.core.feature.leave.contracts.response.LeaveRequestDetailsResponse;
import com.haldia.core.feature.leave.contracts.response.LeaveRequestResponse;
import com.haldia.core.feature.leave.service.LeaveService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leaves")
@Slf4j
public class LeaveController {

    @Autowired
    private LeaveService leaveService;

    @PostMapping("/apply")
    public ResponseEntity<ApiSuccessRes<String>> applyLeave(@RequestBody @Valid ApplyLeaveRequest request) {
        log.info("Receive request to apply leave in controller");
        String response = leaveService.applyLeave(request);
        return new ResponseEntity<>(ApiSuccessRes.<String>builder()
                .data(response)
                .build(), HttpStatus.OK);
    }

    @GetMapping("/employee/request")
    public ResponseEntity<ApiSuccessRes<SearchDetailsRes<LeaveRequestResponse>>> employeeLeaveRequestList(@RequestParam(value = "page",defaultValue = "0") int page,
                                                                                                          @RequestParam(value = "size",defaultValue = "10") int size, @RequestParam(required = false, value = "status") List<LeaveStatus> status) {
        log.info("Receive request to get employee leave request list in controller");
        SearchDetailsRes<LeaveRequestResponse> response = leaveService.employeeLeaveRequestList(page, size, status);
        return new ResponseEntity<>(ApiSuccessRes.<SearchDetailsRes<LeaveRequestResponse>>builder()
                .data(response)
                .build(), HttpStatus.OK);
    }

    @GetMapping("/dashboard")
    public ResponseEntity<ApiSuccessRes<LeaveDashboardResponse>> leaveDashboard() {
        log.info("Receive request to get leave dashboard in controller");
        LeaveDashboardResponse response = leaveService.leaveDashboard();
        return new ResponseEntity<>(ApiSuccessRes.<LeaveDashboardResponse>builder()
                .data(response)
                .build(), HttpStatus.OK);
    }

    @GetMapping("/employee/request/{id}/details")
    public ResponseEntity<ApiSuccessRes<LeaveRequestDetailsResponse>> leaveRequestDetails(@PathVariable("id") String id) {
        log.info("Receive request to get leave request details in controller");
        LeaveRequestDetailsResponse response = leaveService.leaveRequestDetails(id);
        return new ResponseEntity<>(ApiSuccessRes.<LeaveRequestDetailsResponse>builder()
                .data(response)
                .build(), HttpStatus.OK);
    }


    @PatchMapping("/employee/request/{id}/status/{status}")
    public ResponseEntity<ApiSuccessRes<String>> updateLeaveStatus(@PathVariable("id") String id,
                                                                                         @PathVariable("status") LeaveStatus status,@RequestBody(required = false) UpdateLeaveStatusRequest request) {
        log.info("Receive request to update leave request status in controller");
        String response = leaveService.updateLeaveStatus(id,status,request);
        return new ResponseEntity<>(ApiSuccessRes.<String>builder()
                .data(response)
                .build(), HttpStatus.OK);
    }
}