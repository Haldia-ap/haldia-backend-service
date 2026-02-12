package com.haldia.db.contracts.interfaces.user;

import com.haldia.common.enums.ZoneAssignStatus;
import com.haldia.db.contracts.entities.user.EmployeeZoneMappingEntity;
import com.haldia.db.contracts.entities.zone.dto.ZoneEmployeeAssignCount;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface EmployeeZoneMappingRepository extends MongoRepository<EmployeeZoneMappingEntity, String> {

  Optional<EmployeeZoneMappingEntity> findByEmployeeAuthIdAndZoneIdAndStatus(String employeeId, String zoneId,
      ZoneAssignStatus assign);

  @Query("{ 'employeeAuthId': ?0, 'assignedAt': { $lte: ?1 }, 'unassignedAt': null,'status':'assign' }")
  List<EmployeeZoneMappingEntity> findByAuthIdAndCurrentDate(String authId, LocalDateTime now);

  @Query("{ 'zoneId': ?0, 'assignedAt': { $lte: ?1 }, 'unassignedAt': null,'status':'assign' }")
  List<EmployeeZoneMappingEntity> findByZoneIdAndCurrentDate(String zoneIde, LocalDateTime now);

  @Aggregation(pipeline = {
      "{ $group: { _id: '$zoneId', count: { $sum: 1 } } }"
  })
  List<ZoneEmployeeAssignCount> getZoneWiseCount();
}
