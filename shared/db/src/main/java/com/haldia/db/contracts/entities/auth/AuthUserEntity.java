package com.haldia.db.contracts.entities.auth;

import com.haldia.common.enums.AuthStatus;
import com.haldia.db.contracts.entities.base.BaseEntity;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "auth_users")
public class AuthUserEntity extends BaseEntity {
  @Id
  private String id;
  private String username;
  private String password;
  private String deviceId;
  private String deviceToken;
  private String validationToken;
  private String employeeId;
  private AuthStatus status;
  private String role;
}
