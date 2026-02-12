package com.haldia.core.feature.employee.contracts.response;

import com.haldia.common.dto.tracking.LocationDetails;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class EmployeeResponse {
  @Id
  private String id;
  private String firstName;
  private String lastName;
  private String email;
  private String phoneNumber;
  private String phoneNumberPrefix;
  private String profilePic;
  private String employeeId;
  private String departmentName;
  private String authUserId;
  private String shiftStartTime;
  private String shiftEndTime;
  private AuthUserResponse authUser;
  private List<AssignedZones> assignedZones;

  @Data
  public static class AssignedZones {
    private String zoneId;
    private String zoneName;
    private LocalDateTime assignedAt;
    private List<LocationDetails> locationDetails;
    private String areaName;
    private String areaType;
    private String drawingTool;
    private long radius;
      private String address;
  }
}
