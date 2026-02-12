package com.haldia.core.feature.team.contracts.request;

import com.haldia.db.contracts.entities.user.EmployeeLevel;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;
import java.util.Objects;
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EmployeeHierarchyReq {

    String authId;
    EmployeeLevel level;
    List<EmployeeHierarchyReq> hierarchies;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeHierarchyReq that = (EmployeeHierarchyReq) o;
        return Objects.equals(authId, that.authId) && level == that.level && Objects.equals(hierarchies, that.hierarchies);
    }

    @Override
    public int hashCode() {
        return Objects.hash(authId, level, hierarchies);
    }
}

