package com.haldia.core.feature.leave.service;


import com.haldia.common.dto.base.SearchDetailsRes;
import com.haldia.common.enums.LeaveStatus;
import com.haldia.core.feature.leave.contracts.request.ApplyLeaveRequest;
import com.haldia.core.feature.leave.contracts.request.UpdateLeaveStatusRequest;
import com.haldia.core.feature.leave.contracts.response.LeaveDashboardResponse;
import com.haldia.core.feature.leave.contracts.response.LeaveRequestDetailsResponse;
import com.haldia.core.feature.leave.contracts.response.LeaveRequestResponse;

import java.util.List;

public interface LeaveService {

    String applyLeave(ApplyLeaveRequest request);

    SearchDetailsRes<LeaveRequestResponse> employeeLeaveRequestList(int page, int size, List<LeaveStatus> status);

    LeaveDashboardResponse leaveDashboard();

    LeaveRequestDetailsResponse leaveRequestDetails(String id);

    String updateLeaveStatus(String id, LeaveStatus status, UpdateLeaveStatusRequest comments);
}
