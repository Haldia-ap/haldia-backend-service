package com.haldia.core.feature.tracking.contracts.response;

import java.time.LocalDateTime;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
public class EmployeeTrackLocationResponse {
    private String id;
    private String employeeAuthId;
    private double latitude;
    private double longitude;
    private LocalDateTime trackedAt;
}
