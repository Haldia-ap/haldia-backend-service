package com.haldia.core.feature.employee.contracts.request;

import lombok.Data;

@Data
public class EmployeeOnBoardRequest {
  private String firstName;
  private String lastName;
  private String email;
  private String employeeId;
  private String authId;
  private String password;
  private String phoneNumber;
  private String profilePic;
  private String phoneNumberPrefix;
}
