package com.haldia.db.contracts.interfaces.leave;


import com.haldia.db.contracts.entities.leave.EmployeeLeaveDetails;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeeLeaveDetailsRepository extends MongoRepository<EmployeeLeaveDetails, String> {
    Optional<EmployeeLeaveDetails> findByAuthIdAndLeaveType(String authId, String leaveType);

    List<EmployeeLeaveDetails> findByAuthId(String authId);
}
