package com.haldia.core.feature.employee.mapper;

import com.haldia.core.feature.employee.contracts.request.EmployeeOnBoardRequest;
import com.haldia.core.feature.employee.contracts.response.EmployeeResponse;
import com.haldia.db.contracts.entities.user.EmployeeEntity;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

  EmployeeEntity fromOnBoardRequestToEntity(EmployeeOnBoardRequest request);

  EmployeeResponse fromEntityToOnBoardResponse(EmployeeEntity employee);

  List<EmployeeResponse> fromEntityListToResponseList(List<EmployeeEntity> employees);
}
