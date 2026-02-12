package com.haldia.core.feature.leave.service.impl;

import com.haldia.common.dto.base.SearchDetailsRes;
import com.haldia.common.enums.LeaveStatus;
import com.haldia.common.exceptionHandler.ExceptionUtils;
import com.haldia.common.utils.AppUtils;
import com.haldia.core.feature.leave.contracts.request.ApplyLeaveRequest;
import com.haldia.core.feature.leave.contracts.request.UpdateLeaveStatusRequest;
import com.haldia.core.feature.leave.contracts.response.LeaveDashboardResponse;
import com.haldia.core.feature.leave.contracts.response.LeaveRequestDetailsResponse;
import com.haldia.core.feature.leave.contracts.response.LeaveRequestResponse;
import com.haldia.core.feature.leave.mapper.LeaveMapper;
import com.haldia.core.feature.leave.service.LeaveService;
import com.haldia.db.contracts.entities.leave.EmployeeLeaveDetails;
import com.haldia.db.contracts.entities.leave.LeaveRequest;
import com.haldia.db.contracts.entities.user.EmployeeEntity;
import com.haldia.db.contracts.interfaces.leave.EmployeeLeaveDetailsRepository;
import com.haldia.db.contracts.interfaces.leave.LeaveRequestRepository;
import com.haldia.db.contracts.interfaces.user.EmployeeRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class DefLeaveService implements LeaveService {
    @Autowired
    private LeaveMapper leaveMapper;

    @Autowired
    private LeaveRequestRepository leaveRequestRepository;

    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private EmployeeLeaveDetailsRepository employeeLeaveDetailsRepository;

    @Override
    public String applyLeave(ApplyLeaveRequest request) {
        Optional<EmployeeLeaveDetails> employeeLeaveDetails = employeeLeaveDetailsRepository.findByAuthIdAndLeaveType(request.getAuthId(),request.getLeaveType());
        if(employeeLeaveDetails.isPresent() && employeeLeaveDetails.get().getLeaveBalance() < request.getLeavesApplied()) {
            throw ExceptionUtils.validationException("Insufficient leave balance");
        }
        List<LeaveStatus> statuses = List.of(LeaveStatus.PENDING, LeaveStatus.APPROVED);
        List<LeaveRequest> leaveRequests = leaveRequestRepository.findLeaveAuthIdAndStatusInAndRequestsByDate(request.getAuthId(),statuses,request.getStartDate(),request.getEndDate());
        if(AppUtils.isNotEmpty(leaveRequests)) {
            throw ExceptionUtils.validationException("Leave request already exists for the given date range");
        }
        LeaveRequest leaveRequest = leaveMapper.fromApplyLeaveRequestToEntity(request);
        leaveRequest.setStatus(LeaveStatus.PENDING);
        leaveRequestRepository.save(leaveRequest);
        return leaveRequest.getId();
    }

    @Override
    public SearchDetailsRes<LeaveRequestResponse> employeeLeaveRequestList(int page, int size, List<LeaveStatus> status) {
        Query query = new Query();
        if (status != null && !status.isEmpty()) {
            query.addCriteria(Criteria.where("status").in(status));
        }
        long count = mongoTemplate.count(query, LeaveRequest.class);

        query.skip((long) (page - 1) * size).limit(size);
        List<LeaveRequest> leaveRequests = mongoTemplate.find(query, LeaveRequest.class);

        SearchDetailsRes<LeaveRequestResponse> response = new SearchDetailsRes<>();
        if (AppUtils.isNotEmpty(leaveRequests)) {
            List<LeaveRequestResponse> leaveRequestResponses = leaveMapper.fromLeaveRequestEntityToResponseList(leaveRequests);
            response.setResult(leaveRequestResponses);
            List<ObjectId> authIds = leaveRequests.stream().map(x->new ObjectId(x.getAuthId())).toList();
            employeeRepository.findByAuthIds(authIds).forEach(employee -> {
                leaveRequestResponses.stream()
                        .filter(lr -> lr.getAuthId().equals(employee.getAuthUser().getId()))
                        .forEach(lr -> {
                            lr.setEmployeeName(employee.getFirstName() + " " + employee.getLastName());
                            lr.setEmployeeId(employee.getEmployeeId());
                        });
            });
        } else {
            response.setResult(List.of());
        }
        response.setTotalCount(count);
        return response;
    }

    @Override
    public LeaveDashboardResponse leaveDashboard() {
        LocalDate today = LocalDate.now();

        List<LeaveRequest> leaveRequestsByDate = leaveRequestRepository.findLeaveRequestsByDate(today, today);
        long approvedCount = leaveRequestsByDate.stream().filter(x -> x.getStatus() == LeaveStatus.APPROVED).count();
        long rejectedCount = leaveRequestsByDate.stream().filter(x -> x.getStatus() == LeaveStatus.REJECTED).count();
        LeaveDashboardResponse response = new LeaveDashboardResponse();
        response.setApprovedToday(approvedCount);
        response.setRejectedToday(rejectedCount);
        long pendingRequest = leaveRequestRepository.countByStatus(LeaveStatus.PENDING);
        response.setPendingRequests(pendingRequest);
        List<LeaveRequest> leaveRequestsTomorrow = leaveRequestRepository.findLeaveRequestsByDate(today.plusDays(1), today.plusDays(1));
        long upcomingCount = leaveRequestsTomorrow.stream().filter(x -> x.getStatus() == LeaveStatus.APPROVED).count();
        response.setUpcomingLeaves(upcomingCount);
        return response;
    }

    @Override
    public LeaveRequestDetailsResponse leaveRequestDetails(String id) {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(id).orElseThrow(() -> ExceptionUtils.resourceNotFoundException("Leave request not found"));
        EmployeeEntity employeeEntity = employeeRepository.findByAuthId(leaveRequest.getAuthId()).orElseThrow(() -> ExceptionUtils.resourceNotFoundException("Employee not found"));
        List<LeaveRequest> leaveRequests = leaveRequestRepository.findByAuthId(leaveRequest.getAuthId());
        List<EmployeeLeaveDetails> employeeLeaveDetails = employeeLeaveDetailsRepository.findByAuthId(leaveRequest.getAuthId());
        LeaveRequestDetailsResponse leaveRequestDetailsResponse = leaveMapper.fromLeaveRequestEntityToDetailsResponse(leaveRequest, employeeEntity, leaveRequests, employeeLeaveDetails);
        return leaveRequestDetailsResponse;
    }

    @Override
    public String updateLeaveStatus(String id, LeaveStatus status, UpdateLeaveStatusRequest request) {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(id).orElseThrow(() -> ExceptionUtils.resourceNotFoundException("Leave request not found"));
        leaveRequest.setStatus(status);
        leaveRequest.setReason(request.getReason());
        leaveRequestRepository.save(leaveRequest);
        employeeLeaveDetailsRepository.findByAuthIdAndLeaveType(leaveRequest.getAuthId(), leaveRequest.getLeaveType()).ifPresent(employeeLeaveDetails -> {
            if (status == LeaveStatus.APPROVED) {
                double newBalance = employeeLeaveDetails.getLeaveBalance() - leaveRequest.getLeavesApplied();
                employeeLeaveDetails.setLeaveBalance(newBalance);
                employeeLeaveDetailsRepository.save(employeeLeaveDetails);
            }
        });
        return "Leave request status updated successfully";
    }
}
