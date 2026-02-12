package com.haldia.db.contracts.interfaces.departments;

import com.haldia.db.contracts.entities.departments.DepartmentEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DepartmentRepository extends MongoRepository<DepartmentEntity, String> {

}
