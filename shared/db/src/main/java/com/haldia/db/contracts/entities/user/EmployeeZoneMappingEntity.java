package com.haldia.db.contracts.entities.user;

import com.haldia.common.enums.ZoneAssignStatus;
import com.haldia.db.contracts.entities.base.BaseEntity;
import java.time.LocalDateTime;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "employee_zone_mappings")
public class EmployeeZoneMappingEntity extends BaseEntity {
    @Id
    private String id;
    @Indexed
    private String employeeAuthId;
    private String zoneId;
    private LocalDateTime assignedAt;
    private LocalDateTime unassignedAt;
    private ZoneAssignStatus status;
}
