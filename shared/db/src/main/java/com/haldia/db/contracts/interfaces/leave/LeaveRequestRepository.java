package com.haldia.db.contracts.interfaces.leave;

import com.haldia.common.enums.LeaveStatus;
import com.haldia.db.contracts.entities.leave.LeaveRequest;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface LeaveRequestRepository extends MongoRepository<LeaveRequest, String>  {
    @Query(value = "{'startDate': {$lte: ?1}, 'startDate': {$gte: ?0}}")
    List<LeaveRequest> findLeaveRequestsByDate(LocalDate date1, LocalDate date2);

    long countByStatus(LeaveStatus leaveStatus);

    List<LeaveRequest> findByAuthId(String authId);

    @Query("{ 'authId': ?0, 'status': {$in:?1}, $or: [ { 'startDate': { $lte: ?3, $gte: ?2 } }, { 'endDate': { $lte: ?3, $gte: ?2 } } ] }")
    List<LeaveRequest> findLeaveAuthIdAndStatusInAndRequestsByDate(String authId, List<LeaveStatus> leaveStatus, LocalDate startDate, LocalDate endDate);
}
