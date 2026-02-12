package com.haldia.db.contracts.entities.leave;

import com.haldia.common.enums.LeaveStatus;
import com.haldia.db.contracts.entities.base.BaseEntity;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@Document(collection = "leave_request")
public class LeaveRequest extends BaseEntity {
    @Id
    private String id;
    private String authId;
    private String leaveType;
    private Double leavesApplied;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
    private LeaveStatus status; // e.g., "APPROVED", "REJECTED", "PENDING"
}
