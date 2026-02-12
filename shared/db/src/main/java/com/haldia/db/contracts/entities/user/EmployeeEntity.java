package com.haldia.db.contracts.entities.user;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.haldia.db.contracts.entities.auth.AuthUserEntity;
import com.haldia.db.contracts.entities.base.BaseEntity;
import java.time.LocalTime;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;


@Data
@Document(collection = "employees")
public class EmployeeEntity extends BaseEntity {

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
  @DBRef(lazy = true)
  private EmployeeEntity manager;

  private AuthUserEntity authUser;

  @Field
  private String teamId;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
  private String shiftStartTime;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
  private String shiftEndTime;
}
