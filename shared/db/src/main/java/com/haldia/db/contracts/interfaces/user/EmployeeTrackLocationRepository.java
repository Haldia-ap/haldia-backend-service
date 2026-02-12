package com.haldia.db.contracts.interfaces.user;


import com.haldia.db.contracts.entities.user.EmployeeTrackLocationEntity;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EmployeeTrackLocationRepository extends MongoRepository<EmployeeTrackLocationEntity, String> {

  List<EmployeeTrackLocationEntity> findByEmployeeAuthIdAndTrackedAtBetween(String employeeId, LocalDateTime localDateTime, LocalDateTime localDateTime1);
}
