package com.haldia.core.feature.leave.mapper;

import com.haldia.core.feature.leave.contracts.request.ApplyLeaveRequest;
import com.haldia.core.feature.leave.contracts.response.LeaveRequestDetailsResponse;
import com.haldia.core.feature.leave.contracts.response.LeaveRequestResponse;
import com.haldia.db.contracts.entities.leave.EmployeeLeaveDetails;
import com.haldia.db.contracts.entities.leave.LeaveRequest;
import com.haldia.db.contracts.entities.user.EmployeeEntity;
import org.mapstruct.Mapper;

import java.util.ArrayList;
import java.util.List;

@Mapper(componentModel = "spring")
public interface LeaveMapper {

    LeaveRequest fromApplyLeaveRequestToEntity(ApplyLeaveRequest request);

    List<LeaveRequestResponse> fromLeaveRequestEntityToResponseList(List<LeaveRequest> leaveRequests);

    default LeaveRequestDetailsResponse fromLeaveRequestEntityToDetailsResponse(LeaveRequest leaveRequest, EmployeeEntity employeeEntity, List<LeaveRequest> leaveRequests, List<EmployeeLeaveDetails> employeeLeaveDetails){
        LeaveRequestDetailsResponse response = new LeaveRequestDetailsResponse();
        response.setId(leaveRequest.getId());
        response.setEmployeeId(employeeEntity.getEmployeeId());
        response.setEmployeeName(employeeEntity.getFirstName() + " " + employeeEntity.getLastName());
        response.setLeaveType(leaveRequest.getLeaveType());
        response.setTotalLeaves(leaveRequest.getLeavesApplied());
        response.setStartDate(leaveRequest.getStartDate());
        response.setEndDate(leaveRequest.getEndDate());
        response.setReason(leaveRequest.getReason());
        response.setStatus(leaveRequest.getStatus());
        List<LeaveRequestDetailsResponse.LeaveBalance> leaveBalances = new ArrayList<>();
        for(EmployeeLeaveDetails eld : employeeLeaveDetails){
            LeaveRequestDetailsResponse.LeaveBalance leaveBalance= new LeaveRequestDetailsResponse.LeaveBalance();
            leaveBalance.setLeaveType(eld.getLeaveType());
            leaveBalance.setAvailableLeaves(eld.getLeaveBalance());
            leaveBalances.add(leaveBalance);
        }
        response.setLeaveBalances(leaveBalances);
        List<LeaveRequestDetailsResponse.LeaveHistory> leaveHistories = new ArrayList<>();
        for(LeaveRequest lr : leaveRequests){
            if(lr.getId().equals(leaveRequest.getId())){
                continue;
            }
            LeaveRequestDetailsResponse.LeaveHistory history = new LeaveRequestDetailsResponse.LeaveHistory();
            history.setId(lr.getId());
            history.setLeaveType(lr.getLeaveType());
            history.setLeavesApplied(lr.getLeavesApplied());
            history.setStartDate(lr.getStartDate().toString());
            history.setEndDate(lr.getEndDate().toString());
            history.setReason(lr.getReason());
            history.setStatus(lr.getStatus().name());
            leaveHistories.add(history);
        }
        response.setLeaveHistories(leaveHistories);
        return response;
    }
}
