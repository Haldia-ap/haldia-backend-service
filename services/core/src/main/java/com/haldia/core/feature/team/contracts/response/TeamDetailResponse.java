package com.haldia.core.feature.team.contracts.response;

import com.haldia.db.contracts.entities.teams.EmployeeHierarchy;
import lombok.Data;

import java.util.List;

@Data
public class TeamDetailResponse {
    private String id;
    private String name;
    private String employeeId;
    List<EmployeeHierarchyResponse> employeeHierarchies;
}
