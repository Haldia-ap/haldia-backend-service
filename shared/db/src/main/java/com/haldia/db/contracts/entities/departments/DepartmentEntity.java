package com.haldia.db.contracts.entities.departments;

import com.haldia.db.contracts.entities.base.BaseEntity;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "departments")
public class DepartmentEntity extends BaseEntity {
    @Id
    private String id;
    private String name;
    private String description;
}
