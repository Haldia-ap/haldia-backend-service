package com.haldia.core.feature.tracking.mapper;

import com.haldia.core.feature.tracking.contracts.response.EmployeeTrackLocationResponse;
import com.haldia.db.contracts.entities.user.EmployeeAttendanceEntity;
import com.haldia.db.contracts.entities.user.EmployeeTrackLocationEntity;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmployeeTrackingMapper {

  List<EmployeeTrackLocationResponse> fromEntityListToResponseList(List<EmployeeTrackLocationEntity> employeeAttendanceEntities);

}
