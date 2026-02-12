package com.haldia.db.contracts.entities.zone;

import com.haldia.common.dto.tracking.LocationDetails;
import com.haldia.db.contracts.entities.base.BaseEntity;
import java.util.List;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "zones")
public class ZoneEntity extends BaseEntity {
  @Id
  private String id;
  private String areaName;
  private String areaType;
  private String address;
  private String drawingTool;
  private long radius;
  private double latitude;
  private double longitude;
  private String description;
  private List<LocationDetails> locations;
  @Field(name = "max_workers")
  private int maxWorkers;
}
