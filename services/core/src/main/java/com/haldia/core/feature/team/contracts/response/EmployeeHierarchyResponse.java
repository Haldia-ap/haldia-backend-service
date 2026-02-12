package com.haldia.core.feature.team.contracts.response;


import com.haldia.db.contracts.entities.user.EmployeeLevel;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;
import java.util.Objects;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EmployeeHierarchyResponse {
    String authId;
    String name;
    String employeeId;
    EmployeeLevel level;
    String profilePic;

    List<EmployeeHierarchyResponse> hierarchies;

    public EmployeeHierarchyResponse(String authId, EmployeeLevel level) {
        this.authId = authId;
        this.level = level;
    }

    public EmployeeHierarchyResponse() {
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeHierarchyResponse that = (EmployeeHierarchyResponse) o;
        return Objects.equals(authId, that.authId) && level == that.level && Objects.equals(hierarchies, that.hierarchies);
    }

    @Override
    public int hashCode() {
        return Objects.hash(authId, level, hierarchies);
    }
}
