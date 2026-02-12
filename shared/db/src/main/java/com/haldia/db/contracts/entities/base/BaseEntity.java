package com.haldia.db.contracts.entities.base;

import java.time.LocalDateTime;
import java.util.Date;
import lombok.Data;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
public class BaseEntity {

    @Field(value = "created_by")
    @CreatedBy
    private Long createdBy;

    @Field(value = "updated_by")
    @LastModifiedBy
    private Long updatedBy;

    @Field(value = "created_date")
    @CreatedDate
    private LocalDateTime createdDate;

    @Field(value = "updated_date")
    @LastModifiedDate
    private LocalDateTime updatedDate;

    @Field(value = "deleted")
    private Boolean isDeleted;
}
