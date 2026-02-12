package com.haldia.db.contracts.entities.teams;


import com.haldia.db.contracts.entities.user.EmployeeLevel;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;
import java.util.Objects;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EmployeeHierarchy {
    String authId;
    EmployeeLevel level;
    List<EmployeeHierarchy> hierarchies;

    public EmployeeHierarchy(String authId, EmployeeLevel level) {
        this.authId = authId;
        this.level = level;
    }

    public EmployeeHierarchy() {
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeHierarchy that = (EmployeeHierarchy) o;
        return Objects.equals(authId, that.authId) && level == that.level && Objects.equals(hierarchies, that.hierarchies);
    }

    @Override
    public int hashCode() {
        return Objects.hash(authId, level, hierarchies);
    }
}
