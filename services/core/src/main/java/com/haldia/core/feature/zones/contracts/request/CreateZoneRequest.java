package com.haldia.core.feature.zones.contracts.request;

import com.haldia.common.dto.tracking.LocationDetails;
import java.util.List;
import lombok.Data;

@Data
public class CreateZoneRequest {
    private String areaName;
    private String areaType;
    private String address;
    private String drawingTool;
    private long radius;
    private List<LocationDetails> locations;
    private String description;
    private int maxWorkers;
}
