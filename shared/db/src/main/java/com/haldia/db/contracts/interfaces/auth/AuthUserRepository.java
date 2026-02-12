package com.haldia.db.contracts.interfaces.auth;

import com.haldia.db.contracts.entities.auth.AuthUserEntity;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AuthUserRepository  extends MongoRepository<AuthUserEntity, String> {

  Optional<AuthUserEntity> findByUsername(String username);

  Optional<AuthUserEntity> findByValidationToken(String token);
}
