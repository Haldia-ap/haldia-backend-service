package com.haldia.db.contracts.entities.leave;

import com.haldia.db.contracts.entities.base.BaseEntity;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Data
@Document(collection = "employee_leave_details")
public class EmployeeLeaveDetails extends BaseEntity {
    @Id
    private String id;
    private String authId;
    private String leaveType;
    private Double totalLeaves;
    private Double leaveBalance;
}
