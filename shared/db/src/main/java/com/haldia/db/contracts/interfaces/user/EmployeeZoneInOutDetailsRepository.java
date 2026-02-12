package com.haldia.db.contracts.interfaces.user;

import com.haldia.db.contracts.entities.user.EmployeeAttendanceEntity;
import com.haldia.db.contracts.entities.user.EmployeeZoneInOutDetails;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface EmployeeZoneInOutDetailsRepository extends MongoRepository<EmployeeZoneInOutDetails, String> {

  Optional<EmployeeZoneInOutDetails> findByZoneId(String zoneTackingId);
  @Query("{ 'employeeAuthId': ?0, 'zoneId':?1, 'inTime': {$gt:?2}, 'outTime': null }")
  List<EmployeeZoneInOutDetails> findByEmployeeIdAndZoneIdAndCheckInTime(String employeeAuthId, String zoneId,LocalDateTime dateTime);

  @Query("{ 'employeeAuthId': ?0, 'inTime': {$gt:?1},'inTime': {$lt:?2} }")
  List<EmployeeZoneInOutDetails> findCurrentAttendanceByEmployeeId(String authId, LocalDateTime startDate, LocalDateTime endDate);

  @Query("{ 'inTime': {$gt:?0}, 'outTime': null }")
  List<EmployeeZoneInOutDetails> findByCheckInTime(LocalDateTime dateTime);

  @Query("{'zoneId': ?0, 'inTime': {$gt:?1},'outTime':null}")
  List<EmployeeZoneInOutDetails> findByZoneIdAndCheckInTime(String zoneId, LocalDateTime startDateTime);
}
