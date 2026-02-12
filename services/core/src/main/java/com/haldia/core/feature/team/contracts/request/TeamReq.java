package com.haldia.core.feature.team.contracts.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
public class TeamReq {

    private String name;
    @NotNull(message = "employee should not be null")
    private List<EmployeeHierarchyReq> employeeHierarchies;
}
