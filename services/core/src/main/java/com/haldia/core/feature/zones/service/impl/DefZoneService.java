package com.haldia.core.feature.zones.service.impl;

import com.haldia.common.exceptionHandler.ExceptionUtils;
import com.haldia.common.utils.AppUtils;
import com.haldia.core.feature.zones.contracts.request.CreateZoneRequest;
import com.haldia.core.feature.zones.contracts.request.UpdateZoneRequest;
import com.haldia.core.feature.zones.contracts.response.ZoneEmployeeAssigneeDetails;
import com.haldia.core.feature.zones.contracts.response.ZoneResponse;
import com.haldia.core.feature.zones.mapper.ZoneMapper;
import com.haldia.core.feature.zones.service.ZoneService;
import com.haldia.db.contracts.entities.user.EmployeeEntity;
import com.haldia.db.contracts.entities.user.EmployeeZoneInOutDetails;
import com.haldia.db.contracts.entities.user.EmployeeZoneMappingEntity;
import com.haldia.db.contracts.entities.zone.ZoneEntity;
import com.haldia.db.contracts.entities.zone.dto.ZoneEmployeeAssignCount;
import com.haldia.db.contracts.interfaces.user.EmployeeRepository;
import com.haldia.db.contracts.interfaces.user.EmployeeZoneInOutDetailsRepository;
import com.haldia.db.contracts.interfaces.user.EmployeeZoneMappingRepository;
import com.haldia.db.contracts.interfaces.zone.ZoneRepository;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DefZoneService implements ZoneService {

  @Autowired
  private ZoneMapper zoneMapper;

  @Autowired
  private EmployeeZoneMappingRepository employeeZoneMappingRepository;

  @Autowired
  private EmployeeRepository employeeRepository;

  @Autowired
  private EmployeeZoneInOutDetailsRepository employeeZoneInOutDetailsRepository;

  @Autowired
  private ZoneRepository zoneRepository;
  @Override
  public ZoneResponse addZone(CreateZoneRequest request) {
    ZoneEntity zoneEntity =zoneMapper.toEntity(request);
    zoneEntity = zoneRepository.save(zoneEntity);
    return zoneMapper.toResponse(zoneEntity);
  }

  @Override
  public List<ZoneResponse> list(boolean includePresentWorkerCounts) {
    List<ZoneEntity> zoneEntities = new ArrayList<>();
    zoneEntities = zoneRepository.findAll();
    Map<String, Long> collect = employeeZoneMappingRepository.getZoneWiseCount()
                                                             .stream()
                                                             .collect(Collectors.toMap(ZoneEmployeeAssignCount::getId, ZoneEmployeeAssignCount::getCount));


    List<ZoneResponse> responseList = new ArrayList<>();
    if (!zoneEntities.isEmpty()) {
      zoneEntities.sort(Comparator.comparing(ZoneEntity::getUpdatedDate).reversed());
      zoneEntities = zoneEntities.stream().filter(x->x.getIsDeleted()==null || x.getIsDeleted()==Boolean.FALSE).toList();
      responseList = zoneMapper.toResponseList(zoneEntities);
      for(ZoneResponse zoneResponse : responseList){
        if(collect.containsKey(zoneResponse.getId())){

          zoneResponse.setAssignedEmployeeCount(collect.get(zoneResponse.getId()).intValue());
        }else{
          zoneResponse.setAssignedEmployeeCount(0);
        }
      }
    }
      if (includePresentWorkerCounts) {
          LocalDateTime startOfDay = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0).withNano(0);
          List<EmployeeZoneInOutDetails> employeeZoneInOutDetails = employeeZoneInOutDetailsRepository.findByCheckInTime(startOfDay);
          if (AppUtils.isNotEmpty(employeeZoneInOutDetails)) {
              Map<String, Long> presentCountMap = employeeZoneInOutDetails.stream()
                      .collect(Collectors.groupingBy(EmployeeZoneInOutDetails::getZoneId, Collectors.counting()));
              for (ZoneResponse zoneResponse : responseList) {
                  if (presentCountMap.containsKey(zoneResponse.getId())) {
                      zoneResponse.setPresentWorkers(presentCountMap.get(zoneResponse.getId()).intValue());
                  } else {
                      zoneResponse.setPresentWorkers(0);
                  }
              }
          }
      }
    return responseList;
  }

  @Override
  public void deleteZone(String id) {
    ZoneEntity zoneEntity = zoneRepository.findById(id).orElseThrow(()->new RuntimeException("Zone not found"));
    zoneEntity.setIsDeleted(Boolean.TRUE);
    zoneRepository.save(zoneEntity);
  }

  @Override
  public ZoneResponse updateZone(String id, UpdateZoneRequest request) {
    ZoneEntity zoneEntity = zoneRepository.findById(id).orElseThrow(()->new RuntimeException("Zone not found"));
    ZoneEntity updatedZone = zoneMapper.mapToEntity(request);
    updatedZone.setId(zoneEntity.getId());
    zoneEntity = zoneRepository.save(zoneEntity);
    return zoneMapper.toResponse(zoneEntity);
  }

  @Override
  public List<ZoneEmployeeAssigneeDetails> assignEmployeeDetails(String id) {
    ZoneEntity zoneEntity = zoneRepository.findById(id).orElseThrow(()-> ExceptionUtils.resourceNotFoundException("Zone not found"));
    List<EmployeeZoneMappingEntity> employeeZoneMappingEntities = employeeZoneMappingRepository.findByZoneIdAndCurrentDate(id, LocalDateTime.now());
    List<String> listOfIds = employeeZoneMappingEntities.stream()
                                                   .map(EmployeeZoneMappingEntity::getEmployeeAuthId)
                                                   .toList();
    List<ObjectId> objectIds = listOfIds.stream()
                                        .filter(x -> x != null)
                                        .map(x -> new ObjectId(x))
                                        .toList();
    List<EmployeeEntity> employeeEntities = employeeRepository.findByAuthIds(objectIds);
    List<ZoneEmployeeAssigneeDetails> employeeAssigneeDetails = new ArrayList<>();
     for(EmployeeEntity employeeEntity : employeeEntities){
      ZoneEmployeeAssigneeDetails assigneeDetails = new ZoneEmployeeAssigneeDetails();
      assigneeDetails.setEmployeeName(employeeEntity.getFirstName()+" "+employeeEntity.getLastName());
      assigneeDetails.setEmployeeAuthId(employeeEntity.getAuthUser()
                                                      .getId());
      assigneeDetails.setEmployeeId(employeeEntity.getAuthUser()
                                                  .getEmployeeId());
      assigneeDetails.setDepartment(employeeEntity.getDepartmentName());
      assigneeDetails.setRoles(employeeEntity.getAuthUser().getRole());
      assigneeDetails.setShiftStartTime(employeeEntity.getShiftStartTime());
      assigneeDetails.setShiftEndTime(employeeEntity.getShiftEndTime());
      employeeAssigneeDetails.add(assigneeDetails);
     }
     return employeeAssigneeDetails;
  }
}
