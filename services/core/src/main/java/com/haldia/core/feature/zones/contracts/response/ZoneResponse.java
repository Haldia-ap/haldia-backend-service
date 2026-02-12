package com.haldia.core.feature.zones.contracts.response;

import com.haldia.common.dto.tracking.LocationDetails;
import java.util.List;
import lombok.Data;

@Data
public class ZoneResponse {
  private String id;
  private String areaName;
  private String areaType;
  private String address;
  private String drawingTool;
  private long radius;
  private List<LocationDetails> locations;
  private int assignedEmployeeCount;
  private int maxWorkers;
  private int presentWorkers;
}
