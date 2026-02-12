package com.haldia.core.feature.zones.apis;

import com.haldia.common.dto.base.ApiSuccessRes;
import com.haldia.common.dto.base.GenericApiResponse;
import com.haldia.core.feature.zones.contracts.request.CreateZoneRequest;
import com.haldia.core.feature.zones.contracts.request.UpdateZoneRequest;
import com.haldia.core.feature.zones.contracts.response.ZoneEmployeeAssigneeDetails;
import com.haldia.core.feature.zones.contracts.response.ZoneResponse;
import com.haldia.core.feature.zones.service.ZoneService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/zones")
@Slf4j
public class ZoneController {

  @Autowired
  private ZoneService zoneService;

  @PostMapping()
  public ResponseEntity<ApiSuccessRes<ZoneResponse>> addZone(@RequestBody @Valid CreateZoneRequest request) {
    ZoneResponse response = zoneService.addZone(request);
    return new ResponseEntity<>(ApiSuccessRes.<ZoneResponse>builder()
                                             .data(response)
                                             .build(), HttpStatus.OK);
  }

  @GetMapping("/list")
  public ResponseEntity<ApiSuccessRes<List<ZoneResponse>>> list(@RequestParam(required = false) boolean includePresentWorkerCounts) {
    List<ZoneResponse> response = zoneService.list(includePresentWorkerCounts);
    return new ResponseEntity<>(ApiSuccessRes.<List<ZoneResponse>>builder()
                                             .data(response)
                                             .build(), HttpStatus.OK);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiSuccessRes<GenericApiResponse>> deleteZone(@PathVariable("id") String id) {
    zoneService.deleteZone(id);
    GenericApiResponse response = GenericApiResponse.builder()
                                                      .message("Zone deleted successfully")
                                                      .build();
    return new ResponseEntity<>(ApiSuccessRes.<GenericApiResponse>builder()
                                             .data(response)
                                             .build(), HttpStatus.OK);
  }
  @GetMapping("/{zone_id}/assign-employee")
  public ResponseEntity<ApiSuccessRes<List<ZoneEmployeeAssigneeDetails>>> assignEmployeeDetails(@PathVariable("zone_id") String id) {
    List<ZoneEmployeeAssigneeDetails> response = zoneService.assignEmployeeDetails(id);
    return new ResponseEntity<>(ApiSuccessRes.<List<ZoneEmployeeAssigneeDetails>>builder()
                                             .data(response)
                                             .build(), HttpStatus.OK);
  }
  @PutMapping("/{id}")
  public ResponseEntity<ApiSuccessRes<ZoneResponse>> updateZone(@PathVariable("id") String id,@RequestBody @Valid UpdateZoneRequest request) {
    ZoneResponse response = zoneService.updateZone(id,request);
    return new ResponseEntity<>(ApiSuccessRes.<ZoneResponse>builder()
                                             .data(response)
                                             .build(), HttpStatus.OK);
  }
}
