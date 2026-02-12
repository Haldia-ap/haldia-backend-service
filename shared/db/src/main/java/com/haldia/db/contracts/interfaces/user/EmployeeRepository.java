package com.haldia.db.contracts.interfaces.user;

import com.haldia.db.contracts.entities.user.EmployeeEntity;
import java.util.List;
import java.util.Optional;
import org.bson.types.ObjectId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface EmployeeRepository extends MongoRepository<EmployeeEntity, String> {

  @Query("{ 'authUser.$id': ObjectId(?0) }")
  Optional<EmployeeEntity> findByAuthId(String authId);

  Optional<EmployeeEntity> findByEmail(String email);

  Optional<EmployeeEntity> findByPhoneNumber(String phoneNumber);

  @Query("{ 'firstName': { $regex: ?0, $options: 'i' }}")
  Page<EmployeeEntity> findByNameRegex(String query, PageRequest pageRequest);

  @Query("{ exists: { 'authUser': ObjectId(?0) } }")
  boolean existsByAuthId(String employeeId);

  @Query("{ 'authUser.$id': {$in:?0}}")
  List<EmployeeEntity> findByAuthIds(List<ObjectId> listOfIds);
}
