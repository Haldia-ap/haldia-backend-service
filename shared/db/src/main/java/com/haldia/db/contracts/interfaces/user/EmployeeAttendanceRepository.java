package com.haldia.db.contracts.interfaces.user;

import com.haldia.db.contracts.entities.user.EmployeeAttendanceEntity;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface EmployeeAttendanceRepository extends MongoRepository<EmployeeAttendanceEntity, String> {

  @Query("{ 'employeeAuthId': ?0, 'checkInTime': {$gt:?1}, 'checkOutTime': null }")
  List<EmployeeAttendanceEntity> findByEmployeeIdAndCheckInTime(String employeeAuthId, LocalDateTime dateTime);

  @Query("{ 'employeeAuthId': ?0, 'checkInTime': {$gt:?1}}")
  Optional<EmployeeAttendanceEntity> findCurrentAttendanceByEmployeeId(String authId, LocalDateTime now);
}
