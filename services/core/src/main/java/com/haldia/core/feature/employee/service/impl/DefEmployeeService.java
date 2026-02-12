package com.haldia.core.feature.employee.service.impl;

import com.haldia.common.dto.base.SearchDetailsRes;
import com.haldia.common.enums.ShiftAction;
import com.haldia.common.enums.ZoneAssignStatus;
import com.haldia.common.enums.ZoneInOutEvent;
import com.haldia.common.exceptionHandler.ExceptionUtils;
import com.haldia.common.utils.AppUtils;
import com.haldia.core.feature.employee.contracts.request.EmployeeAttendanceRequest;
import com.haldia.core.feature.employee.contracts.request.EmployeeOnBoardRequest;
import com.haldia.core.feature.employee.contracts.request.ZoneEventRequest;
import com.haldia.core.feature.employee.contracts.response.EmployeeAttendanceDetails;
import com.haldia.core.feature.employee.contracts.response.EmployeeResponse;
import com.haldia.core.feature.employee.contracts.response.SuperAdminEmployeeLocationDetailsViewResponse;
import com.haldia.core.feature.employee.contracts.response.SuperAdminLocationWiseEmployeeCountResponse;
import com.haldia.core.feature.employee.mapper.EmployeeMapper;
import com.haldia.core.feature.employee.service.EmployeeService;
import com.haldia.core.feature.zones.contracts.response.ZoneResponse;
import com.haldia.core.feature.zones.service.ZoneService;
import com.haldia.db.contracts.entities.auth.AuthUserEntity;
import com.haldia.db.contracts.entities.user.EmployeeAttendanceEntity;
import com.haldia.db.contracts.entities.user.EmployeeEntity;
import com.haldia.db.contracts.entities.user.EmployeeLocationReport;
import com.haldia.db.contracts.entities.user.EmployeeZoneInOutDetails;
import com.haldia.db.contracts.entities.user.EmployeeZoneMappingEntity;
import com.haldia.db.contracts.entities.zone.ZoneEntity;
import com.haldia.db.contracts.interfaces.auth.AuthUserRepository;
import com.haldia.db.contracts.interfaces.user.EmployeeAttendanceRepository;
import com.haldia.db.contracts.interfaces.user.EmployeeRepository;
import com.haldia.db.contracts.interfaces.user.EmployeeZoneInOutDetailsRepository;
import com.haldia.db.contracts.interfaces.user.EmployeeZoneMappingRepository;
import com.haldia.db.contracts.interfaces.zone.ZoneRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

@Service
public class DefEmployeeService implements EmployeeService {

  @Autowired
  private EmployeeMapper mapper;

  @Autowired
  private AuthUserRepository authUserRepository;

  @Autowired
  private PasswordEncoder passwordEncoder;
  @Autowired
  private EmployeeRepository employeeRepository;

  @Autowired
  private ZoneRepository zoneRepository;

  @Autowired
  private MongoTemplate mongoTemplate;

  @Autowired
  private EmployeeAttendanceRepository employeeAttendanceRepository;

  @Autowired
  private EmployeeZoneInOutDetailsRepository employeeZoneInOutDetailsRepository;

  @Autowired
  private ZoneService zoneService;

  @Autowired
  private EmployeeZoneMappingRepository employeeZoneMappingRepository;

  @Override
  public EmployeeResponse onboardEmployee(EmployeeOnBoardRequest request) {
    Optional<AuthUserEntity> optionalAuthUser = validateRequest(request);
    EmployeeEntity employee = mapper.fromOnBoardRequestToEntity(request);
    employee = employeeRepository.save(employee);
    optionalAuthUser.ifPresent(authUser -> {
      authUser.setPassword(passwordEncoder.encode(request.getPassword()));
    });
    authUserRepository.save(optionalAuthUser.get());
    return mapper.fromEntityToOnBoardResponse(employee);
  }

  private Optional<AuthUserEntity> validateRequest(EmployeeOnBoardRequest request) {
    Optional<AuthUserEntity> optionalAuthUser = authUserRepository.findById(request.getAuthId());
    if(optionalAuthUser.isEmpty()) {
      throw ExceptionUtils.resourceNotFoundException("Auth User not found with id: " + request.getAuthId());
    }
    employeeRepository.findByEmail(request.getEmail()).ifPresent(existingEmployee -> {
      throw ExceptionUtils.validationException(
          "Employee already exists with email: " + request.getEmail());
    });
    employeeRepository.findByPhoneNumber(request.getPhoneNumber()).ifPresent(existingEmployee -> {
      throw ExceptionUtils.validationException(
          "Employee already exists with phone number: " + request.getPhoneNumber());
    });
    return optionalAuthUser;
  }

  @Override
  public EmployeeResponse fetchByAuthId(String authId) {
    EmployeeEntity employee = employeeRepository.findByAuthId(authId)
                                                .orElseThrow(() ->
                                              ExceptionUtils.resourceNotFoundException(
                                                  "Employee not found with auth id: " + authId)
                                          );

    List<EmployeeZoneMappingEntity> byAuthIdAndCurrentDate = employeeZoneMappingRepository.findByAuthIdAndCurrentDate(authId, LocalDateTime.now());
    Map<String, ZoneEntity> collect = zoneRepository.findAllById(
                                                        byAuthIdAndCurrentDate.stream()
                                                                              .map(EmployeeZoneMappingEntity::getZoneId)
                                                                              .toList()
                                                    )
                                                    .stream()
                                                    .collect(Collectors.toMap(zone -> zone.getId(), zone -> zone, (z1, z2) -> z1));

    List<EmployeeResponse.AssignedZones> assignedZones = new ArrayList<>();
    for (EmployeeZoneMappingEntity mapping : byAuthIdAndCurrentDate) {
      ZoneEntity zone = collect.get(mapping.getZoneId());
      EmployeeResponse.AssignedZones assignedZone = new EmployeeResponse.AssignedZones();
      assignedZone.setZoneId(zone.getId());
      assignedZone.setZoneName(zone.getAreaName());
      assignedZone.setAreaType(zone.getAreaType());
      assignedZone.setDrawingTool(zone.getDrawingTool());
      assignedZone.setRadius(zone.getRadius());
      assignedZone.setLocationDetails(zone.getLocations());
      assignedZone.setAddress(zone.getAddress());
      assignedZones.add(assignedZone);
    }
    EmployeeResponse employeeResponse = mapper.fromEntityToOnBoardResponse(employee);
    employeeResponse.setAssignedZones(assignedZones);
    return employeeResponse;
  }

  @Override
  public SearchDetailsRes<EmployeeResponse> list(int page, int size, String query, String role) {
    Query mongoQuery = new Query();

    if (query != null && !query.isBlank()) {
      mongoQuery.addCriteria(Criteria.where("firstName").regex(query, "i"));
    }
    if (role != null && !role.isBlank()) {
      mongoQuery.addCriteria(Criteria.where("authUser").is(role));
    }
    long total = mongoTemplate.count(mongoQuery, EmployeeEntity.class);
    mongoQuery.with(PageRequest.of(page, size));

    List<EmployeeEntity> employees = mongoTemplate.find(mongoQuery, EmployeeEntity.class);
    List<EmployeeResponse> employeeResponses = mapper.fromEntityListToResponseList(employees);
    SearchDetailsRes<EmployeeResponse> response = new SearchDetailsRes<>();
    response.setTotalCount(total);
    response.setResult(employeeResponses);
    return response;
  }

  @Override
  public void mapZoneToEmployee(String employeeId, String zoneId, ZoneAssignStatus assignAction) {
    if(employeeRepository.findByAuthId(employeeId).isEmpty()) {
      throw ExceptionUtils.resourceNotFoundException("Employee not found with id: " + employeeId);
    }
    if(!zoneRepository.existsById(zoneId)) {
      throw ExceptionUtils.resourceNotFoundException("Zone not found with id: " + zoneId);
    }
    switch (assignAction) {
      case assign -> assignZoneToEmployee(employeeId, zoneId);
      case unassign -> unassignZoneFromEmployee(employeeId, zoneId);
      default -> throw ExceptionUtils.validationException("Invalid zone assign action: " + assignAction);
    }

  }

  private void unassignZoneFromEmployee(String employeeId, String zoneId) {
    EmployeeZoneMappingEntity mapping = employeeZoneMappingRepository.findByEmployeeAuthIdAndZoneIdAndStatus(employeeId, zoneId,ZoneAssignStatus.assign)
                                 .orElseThrow(() -> ExceptionUtils.resourceNotFoundException(
                                     "Zone mapping not found for employee id: " + employeeId + " and zone id: " + zoneId));
    mapping.setEmployeeAuthId(employeeId);
    mapping.setZoneId(zoneId);
    mapping.setUnassignedAt(LocalDateTime.now());
    mapping.setStatus( ZoneAssignStatus.unassign);
    employeeZoneMappingRepository.save(mapping);
  }

  private void assignZoneToEmployee(String employeeId, String zoneId) {
    Optional<EmployeeZoneMappingEntity> optionalEmployeeZoneMapping =employeeZoneMappingRepository.findByEmployeeAuthIdAndZoneIdAndStatus(employeeId, zoneId, ZoneAssignStatus.assign);
    if(optionalEmployeeZoneMapping.isPresent()) {
      throw ExceptionUtils.validationException("Zone already assigned to employee");
    }
    EmployeeZoneMappingEntity mapping = new EmployeeZoneMappingEntity();
    mapping.setEmployeeAuthId(employeeId);
    mapping.setZoneId(zoneId);
    mapping.setAssignedAt(LocalDateTime.now());
    mapping.setStatus( ZoneAssignStatus.assign);
    employeeZoneMappingRepository.save(mapping);
  }

  @Override
  public EmployeeAttendanceDetails markAttendance(ShiftAction shiftAction, EmployeeAttendanceRequest employeeAttendance) {
   if(employeeRepository.findByAuthId(employeeAttendance.getEmployeeAuthId()).isEmpty()) {
     throw ExceptionUtils.resourceNotFoundException("Employee not found with id: " + employeeAttendance.getEmployeeAuthId());
   }
   switch (shiftAction) {
     case checkIn -> markCheckIn(employeeAttendance);
     case checkOut -> markCheckOut(employeeAttendance);
     default -> throw ExceptionUtils.validationException("Invalid shift action: " + shiftAction);
   }

    return currentAttendance(employeeAttendance.getEmployeeAuthId());
  }

  private void markCheckIn(EmployeeAttendanceRequest employeeAttendance) {
    LocalDateTime dateTime = LocalDateTime.now().minusHours(15);

    List<EmployeeAttendanceEntity> byEmployeeIdAndCheckInTime = employeeAttendanceRepository.findByEmployeeIdAndCheckInTime(employeeAttendance.getEmployeeAuthId(), dateTime);
    if(AppUtils.isNotEmpty(byEmployeeIdAndCheckInTime)) {
      throw ExceptionUtils.validationException("Attendance already marked for today");
    }
    EmployeeAttendanceEntity attendanceEntity = new EmployeeAttendanceEntity();
    attendanceEntity.setEmployeeAuthId(employeeAttendance.getEmployeeAuthId());
    attendanceEntity.setCheckInTime(employeeAttendance.getTimestamp());
    attendanceEntity.setLatitudeCheckIn(employeeAttendance.getLatitude());
    attendanceEntity.setLongitudeCheckIn(employeeAttendance.getLongitude());
    employeeAttendanceRepository.save(attendanceEntity);
  }

  private void markCheckOut(EmployeeAttendanceRequest employeeAttendance) {
      employeeAttendanceRepository.findById(employeeAttendance.getAttendanceId()).ifPresentOrElse(attendanceEntity -> {
      attendanceEntity.setCheckOutTime(employeeAttendance.getTimestamp());
      attendanceEntity.setLatitudeCheckOut(employeeAttendance.getLatitude());
      attendanceEntity.setLongitudeCheckOut(employeeAttendance.getLongitude());
      attendanceEntity.setEmployeeAuthId(employeeAttendance.getEmployeeAuthId());
      employeeAttendanceRepository.save(attendanceEntity);
    }, () -> {
      throw ExceptionUtils.resourceNotFoundException("Attendance record not found with id: " + employeeAttendance.getAttendanceId());
    });

  }

  @Override
  public EmployeeAttendanceDetails currentAttendance(String authId) {
    EmployeeAttendanceEntity attendanceEntity = employeeAttendanceRepository.findCurrentAttendanceByEmployeeId(authId, LocalDateTime.now().minusHours(15))
                                                                            .orElseThrow(() -> ExceptionUtils.resourceNotFoundException(
                                                                                "No current attendance found for employee id: " + authId));
    EmployeeAttendanceDetails attendanceDetails = new EmployeeAttendanceDetails();
    attendanceDetails.setAttendanceId(attendanceEntity.getId());
    attendanceDetails.setCheckInTime(attendanceEntity.getCheckInTime());
    attendanceDetails.setCheckOutTime(attendanceEntity.getCheckOutTime());
    attendanceDetails.setLatitudeCheckIn(attendanceEntity.getLatitudeCheckIn());
    attendanceDetails.setLongitudeCheckIn(attendanceEntity.getLongitudeCheckIn());
    attendanceDetails.setLatitudeCheckOut(attendanceEntity.getLatitudeCheckOut());
    attendanceDetails.setLongitudeCheckOut(attendanceEntity.getLongitudeCheckOut());
    return attendanceDetails;
  }

  @Override
  public void zoneInOuAction(ZoneInOutEvent action, ZoneEventRequest request) {
      switch (action) {
        case zone_in -> zoneInAction(request);
        case zone_out -> zoneOutAction(request);
        default -> throw ExceptionUtils.validationException("Invalid zone in/out action: " + action);
      }
  }

  private void zoneOutAction(ZoneEventRequest request) {
    List<EmployeeZoneInOutDetails> byEmployeeIdAndZoneIdAndCheckInTime = employeeZoneInOutDetailsRepository.findByEmployeeIdAndZoneIdAndCheckInTime(request.getEmployeeAuthId(), request.getZoneId(), LocalDateTime.now()
                                                                                                                                                                                                                   .minusHours(23));
    if(CollectionUtils.isEmpty(byEmployeeIdAndZoneIdAndCheckInTime)) {
      throw ExceptionUtils.validationException("Zone not checked in for today");
    }else {
      EmployeeZoneInOutDetails zoneInOutDetails = byEmployeeIdAndZoneIdAndCheckInTime.get(0);
      if(zoneInOutDetails.getOutTime() != null) {
        throw ExceptionUtils.validationException("Zone already checked out for today");
      }else {
        zoneInOutDetails.setOutTime(LocalDateTime.now());
        employeeZoneInOutDetailsRepository.save(zoneInOutDetails);
    }

  }
  }

  private void zoneInAction(ZoneEventRequest request) {
    List<EmployeeZoneInOutDetails> employeeZoneInOutDetails = employeeZoneInOutDetailsRepository.findByEmployeeIdAndZoneIdAndCheckInTime(request.getEmployeeAuthId(),request.getZoneId(), LocalDateTime.now().minusHours(23));

    if(AppUtils.isNotEmpty(employeeZoneInOutDetails)){
      throw ExceptionUtils.validationException("Zone already checked in for today");
    }else {
      EmployeeZoneInOutDetails zoneInDetails = new EmployeeZoneInOutDetails();
      zoneInDetails.setEmployeeAuthId(request.getEmployeeAuthId());
      zoneInDetails.setZoneId(request.getZoneId());
      zoneInDetails.setLatitude(request.getLatitude());
      zoneInDetails.setLongitude(request.getLongitude());
      zoneInDetails.setInTime(LocalDateTime.now());
      employeeZoneInOutDetailsRepository.save(zoneInDetails);
    }

  }

  @Override
  public List<EmployeeLocationReport> locationReport(String authId, LocalDate startDate, LocalDate endDate) {
    List<EmployeeLocationReport> reports = new ArrayList<>();
    LocalDateTime startDateTime = startDate.atStartOfDay();
    LocalDateTime endDateTime = endDate.atTime(23, 59, 59);
    List<EmployeeZoneInOutDetails> employeeZoneInOutDetails =employeeZoneInOutDetailsRepository.findCurrentAttendanceByEmployeeId(authId, startDateTime, endDateTime);
    if(AppUtils.isNotEmpty(employeeZoneInOutDetails)){
      Map<String, ZoneResponse> zoneResponseMap = zoneService.list(false)
                                                     .stream()
                                                     .collect(Collectors.toMap(ZoneResponse::getId, zone -> zone, (z1, z2) -> z1));


      for( EmployeeZoneInOutDetails details : employeeZoneInOutDetails) {
        ZoneResponse zoneResponse = zoneResponseMap.get(details.getZoneId());
        if(zoneResponse != null) {
          EmployeeLocationReport report = new EmployeeLocationReport();
          report.setZoneName(zoneResponse.getAreaName());
          report.setInTime(details.getInTime());
          report.setOutTime(details.getOutTime());
          report.setZoneId(zoneResponse.getId());
          reports.add(report);
        }
      }
      return reports;
    }
    return List.of();
  }

  @Override
  public List<SuperAdminLocationWiseEmployeeCountResponse> superAdminView() {
    LocalDateTime startDateTime = LocalDateTime.now().minusHours(72);
    List<EmployeeZoneInOutDetails> employeeZoneInOutDetails = employeeZoneInOutDetailsRepository.findByCheckInTime(startDateTime);
    if(AppUtils.isNotEmpty(employeeZoneInOutDetails)) {
      Map<String, Long> zoneWiseCount = employeeZoneInOutDetails.stream()
                                                                .collect(Collectors.groupingBy(EmployeeZoneInOutDetails::getZoneId, Collectors.counting()));
      List<SuperAdminLocationWiseEmployeeCountResponse> responses = new ArrayList<>();
      Map<String, ZoneEntity> zoneResponseMap = zoneRepository.findAll()
                                                      .stream()
                                                      .collect(Collectors.toMap(ZoneEntity::getId, zone -> zone, (z1, z2) -> z1));
        for(Map.Entry<String, Long> entry : zoneWiseCount.entrySet()) {
        ZoneEntity zoneResponse = zoneResponseMap.get(entry.getKey());
        if(zoneResponse != null) {
          SuperAdminLocationWiseEmployeeCountResponse response = new SuperAdminLocationWiseEmployeeCountResponse();
          response.setZoneId(zoneResponse.getId());
          response.setZoneName(zoneResponse.getAreaName());
          response.setEmployeeCount(entry.getValue().intValue());
          responses.add(response);
        }
      }
        for (ZoneEntity zoneEntity : zoneResponseMap.values()) {
          if(zoneEntity.getIsDeleted() != null && zoneEntity.getIsDeleted()) {
            continue;
          }
          boolean exists = responses.stream().anyMatch(r -> r.getZoneId().equals(zoneEntity.getId()));
          if (!exists) {
            SuperAdminLocationWiseEmployeeCountResponse response = new SuperAdminLocationWiseEmployeeCountResponse();
            response.setZoneId(zoneEntity.getId());
            response.setZoneName(zoneEntity.getAreaName());
            response.setEmployeeCount(0);
            responses.add(response);
          }
        }
      return responses;
    }
    return List.of();
  }

  @Override
  public List<SuperAdminEmployeeLocationDetailsViewResponse> superAdminDetailsView(String zoneId) {
    LocalDateTime startDateTime = LocalDateTime.now().minusHours(72);
    List<EmployeeZoneInOutDetails> employeeZoneInOutDetails = employeeZoneInOutDetailsRepository.findByZoneIdAndCheckInTime(zoneId, startDateTime);
    if(AppUtils.isNotEmpty(employeeZoneInOutDetails)){
      List<SuperAdminEmployeeLocationDetailsViewResponse> responses = new ArrayList<>();
      List<ObjectId> employeeAuthIds = employeeZoneInOutDetails.stream()
                                                               .map(EmployeeZoneInOutDetails::getEmployeeAuthId)
          .map(ObjectId::new)
                                                               .toList();
      Map<String, EmployeeEntity> employeeEntityMap = employeeRepository.findByAuthIds(employeeAuthIds)
                                                            .stream()
                                                            .collect(Collectors.toMap(employee -> employee.getAuthUser().getId(), employee -> employee, (e1, e2) -> e1));
      for(EmployeeZoneInOutDetails details : employeeZoneInOutDetails) {
        EmployeeEntity employeeEntity = employeeEntityMap.get(details.getEmployeeAuthId());
        if(employeeEntity != null) {
          SuperAdminEmployeeLocationDetailsViewResponse response = new SuperAdminEmployeeLocationDetailsViewResponse();
          response.setEmployeeAuthId(employeeEntity.getAuthUser().getId());
          response.setEmployeeName(employeeEntity.getFirstName() + " " + employeeEntity.getLastName());
          response.setInTime(details.getInTime());
          response.setRole(employeeEntity.getAuthUser().getRole());
          response.setLatitude(details.getLatitude());
          response.setLongitude(details.getLongitude());
          response.setEmployeeAuthId(employeeEntity.getAuthUser().getId());
          response.setEmployeeId(employeeEntity.getAuthUser().getEmployeeId());
          responses.add(response);
        }
      }
      return responses;
    }
    return List.of();
  }
}
