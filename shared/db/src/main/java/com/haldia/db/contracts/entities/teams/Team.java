package com.haldia.db.contracts.entities.teams;

import com.haldia.db.contracts.entities.base.BaseEntity;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.List;
import java.util.Set;

@Data
public class Team extends BaseEntity {
    @Id private String id;

    @Field(order = 2)
    private String name;

    @Field(order = 3)
    private Set<String> authIds;

    @Field(name = "employeeHierarchy")
    private List<EmployeeHierarchy> employeeHierarchies;
}
