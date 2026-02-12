package com.haldia.core.feature.zones.service;


import com.haldia.core.feature.zones.contracts.request.CreateZoneRequest;
import com.haldia.core.feature.zones.contracts.request.UpdateZoneRequest;
import com.haldia.core.feature.zones.contracts.response.ZoneEmployeeAssigneeDetails;
import com.haldia.core.feature.zones.contracts.response.ZoneResponse;
import java.util.List;

public interface ZoneService {

  ZoneResponse addZone(CreateZoneRequest request);

  List<ZoneResponse> list(boolean includePresentWorkerCounts);

  void deleteZone(String id);

  ZoneResponse updateZone(String id, UpdateZoneRequest request);

  List<ZoneEmployeeAssigneeDetails> assignEmployeeDetails(String id);
}
