package com.haldia.db.changelog;

import com.github.cloudyrock.mongock.ChangeLog;
import com.github.cloudyrock.mongock.ChangeSet;
import com.haldia.db.contracts.entities.auth.AuthUserEntity;
import com.haldia.db.contracts.entities.departments.DepartmentEntity;
import com.haldia.db.contracts.entities.leave.EmployeeLeaveDetails;
import com.haldia.db.contracts.entities.user.EmployeeEntity;
import com.haldia.db.contracts.interfaces.auth.AuthUserRepository;
import com.haldia.db.contracts.interfaces.departments.DepartmentRepository;
import com.haldia.db.contracts.interfaces.leave.EmployeeLeaveDetailsRepository;
import com.haldia.db.contracts.interfaces.leave.LeaveRequestRepository;
import com.haldia.db.contracts.interfaces.user.EmployeeRepository;
import java.util.ArrayList;
import java.util.List;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Data
@Slf4j
@ChangeLog
public class DataSeeding {
  @ChangeSet(order = "001", id = "departmentDataSeeding", author = "haldia")
  public void seedAnswerPoints(DepartmentRepository departmentRepository) throws Exception{
    List<DepartmentEntity> departmentEntityList= new ArrayList<>();
    DepartmentEntity departmentEntity = new DepartmentEntity();
    departmentEntity.setName("Security");
    departmentEntity.setDescription("Handles all security related tasks");
    departmentEntityList.add(departmentEntity);

    DepartmentEntity operationsDepartment = new DepartmentEntity();
    operationsDepartment.setName("Operations");
    operationsDepartment.setDescription("Handles all operational tasks");
    departmentEntityList.add(departmentEntity);

    DepartmentEntity supervisionDepartment = new DepartmentEntity();
    supervisionDepartment.setName("Supervision");
    supervisionDepartment.setDescription("Handles all supervision related tasks");
    departmentEntityList.add(departmentEntity);

    departmentRepository.saveAll(departmentEntityList);
  }
  @ChangeSet(order = "002", id = "employeeDataSeeding4", author = "haldia")
  public void employeeSave(EmployeeRepository employeeRepository,DepartmentRepository departmentRepository,
      AuthUserRepository authUserRepository) throws Exception {

    AuthUserEntity authUser = new AuthUserEntity();
    authUser.setUsername("9876543210");
    authUser.setPassword("Password@123");
    authUser.setEmployeeId("EMP001");
    authUser.setRole("MANAGER");
    authUserRepository.save(authUser);

    AuthUserEntity authUser2 = new AuthUserEntity();
    authUser2.setUsername("8765432109");
    authUser2.setPassword("Password@123");
    authUser2.setEmployeeId("EMP002");
    authUser2.setRole("EMPLOYEE");
    authUserRepository.save(authUser2);

    AuthUserEntity authUser3 = new AuthUserEntity();
    authUser3.setUsername("7654321098");
    authUser3.setPassword("Password@123");
    authUser3.setEmployeeId("EMP003");
    authUser3.setRole("EMPLOYEE");
    authUserRepository.save(authUser3);

    AuthUserEntity authUser4 = new AuthUserEntity();
    authUser4.setUsername("6543210987");
    authUser4.setPassword("Password@123");
    authUser4.setEmployeeId("EMP004");
    authUser4.setRole("EMPLOYEE");
    authUserRepository.save(authUser4);


    EmployeeEntity employeeEntity = new EmployeeEntity();
    employeeEntity.setFirstName("Rajesh");
    employeeEntity.setLastName("Kumar");
    employeeEntity.setAuthUser(authUser);
    employeeEntity.setEmployeeId("EMP001");
    employeeEntity.setDepartmentName("Security");
    employeeEntity.setPhoneNumber("9876543210");
    employeeEntity.setPhoneNumberPrefix("+91");
    employeeEntity.setShiftStartTime("09:00");
    employeeEntity.setShiftEndTime("17:00");
    employeeRepository.save(employeeEntity);

    EmployeeEntity employeeEntity2 = new EmployeeEntity();
    employeeEntity2.setFirstName("Amit");
    employeeEntity2.setLastName("Sharma");
    employeeEntity2.setAuthUser(authUser2);
    employeeEntity2.setEmployeeId("EMP002");
    employeeEntity2.setDepartmentName("Operations");
    employeeEntity2.setPhoneNumber("8765432109");
    employeeEntity2.setPhoneNumberPrefix("+91");
    employeeEntity2.setShiftStartTime("09:00");
    employeeEntity2.setShiftEndTime("17:00");
    employeeEntity2.setManager(employeeEntity);

    EmployeeEntity employeeEntity3 = new EmployeeEntity();
    employeeEntity3.setFirstName("Vikram");
    employeeEntity3.setLastName("Singh");
    employeeEntity3.setAuthUser(authUser3);
    employeeEntity3.setEmployeeId("EMP003");
    employeeEntity3.setDepartmentName("Supervision");
    employeeEntity3.setPhoneNumber("7654321098");
    employeeEntity3.setPhoneNumberPrefix("+91");
    employeeEntity3.setShiftStartTime("10:00");
    employeeEntity3.setShiftStartTime("18:00");
    employeeEntity3.setManager(employeeEntity);

    EmployeeEntity employeeEntity4 = new EmployeeEntity();
    employeeEntity4.setFirstName("Suresh");
    employeeEntity4.setLastName("Patel");
    employeeEntity4.setAuthUser(authUser4);
    employeeEntity4.setEmployeeId("EMP004");
    employeeEntity4.setDepartmentName("Security");
    employeeEntity4.setPhoneNumber("6543210987");
    employeeEntity4.setPhoneNumberPrefix("+91");
    employeeEntity4.setShiftStartTime("09:00");
    employeeEntity4.setShiftEndTime("17:00");
    employeeEntity4.setManager(employeeEntity);

    List<EmployeeEntity> employeeEntities = new ArrayList<>();
    employeeEntities.add(employeeEntity);
    employeeEntities.add(employeeEntity2);
    employeeEntities.add(employeeEntity3);
    employeeEntities.add(employeeEntity4);
    employeeRepository.saveAll(employeeEntities);

  }
  @ChangeSet(order = "002", id = "employeeDataSeeding7", author = "haldia")
  public void employeeLeaveDataSeed(EmployeeRepository employeeRepository,EmployeeLeaveDetailsRepository employeeLeaveDetailsRepository, LeaveRequestRepository leaveRequestRepository,AuthUserRepository authUserRepository){
    List<EmployeeEntity> employeeEntities = employeeRepository.findAll();
    for(EmployeeEntity employeeEntity : employeeEntities){
      if(employeeEntity.getAuthUser() == null) {
        continue;
      }
      String authId = employeeEntity.getAuthUser().getId();
      EmployeeLeaveDetails employeeLeaveDetails = new EmployeeLeaveDetails();
      employeeLeaveDetails.setAuthId(authId);
      employeeLeaveDetails.setLeaveType("ANNUAL");
        employeeLeaveDetails.setTotalLeaves(20.0);
        employeeLeaveDetails.setLeaveBalance(20.0);
        employeeLeaveDetailsRepository.save(employeeLeaveDetails);

        EmployeeLeaveDetails sickLeaveDetails = new EmployeeLeaveDetails();
        sickLeaveDetails.setAuthId(authId);
        sickLeaveDetails.setLeaveType("SICK");
        sickLeaveDetails.setTotalLeaves(10.0);
        sickLeaveDetails.setLeaveBalance(10.0);
        employeeLeaveDetailsRepository.save(sickLeaveDetails);

        EmployeeLeaveDetails casualLeaveDetails = new EmployeeLeaveDetails();
        casualLeaveDetails.setAuthId(authId);
        casualLeaveDetails.setLeaveType("PERSONAL");
        casualLeaveDetails.setTotalLeaves(8.0);
        casualLeaveDetails.setLeaveBalance(8.0);
        employeeLeaveDetailsRepository.save(casualLeaveDetails);

    }
  }

  @ChangeSet(order = "002", id = "employeeDataSeedingV2", author = "haldia")
  public void employeeSaveV2(EmployeeRepository employeeRepository,DepartmentRepository departmentRepository,
                           AuthUserRepository authUserRepository) throws Exception {

    AuthUserEntity authUser = new AuthUserEntity();
    authUser.setUsername("987654321");
    authUser.setPassword("Password@123");
    authUser.setEmployeeId("EMP006");
    authUser.setRole("MANAGER");
    authUserRepository.save(authUser);

    AuthUserEntity authUser2 = new AuthUserEntity();
    authUser2.setUsername("876543210");
    authUser2.setPassword("Password@123");
    authUser2.setEmployeeId("EMP007");
    authUser2.setRole("EMPLOYEE");
    authUserRepository.save(authUser2);

    AuthUserEntity authUser3 = new AuthUserEntity();
    authUser3.setUsername("765432109");
    authUser3.setPassword("Password@123");
    authUser3.setEmployeeId("EMP008");
    authUser3.setRole("EMPLOYEE");
    authUserRepository.save(authUser3);

    AuthUserEntity authUser4 = new AuthUserEntity();
    authUser4.setUsername("654321098");
    authUser4.setPassword("Password@123");
    authUser4.setEmployeeId("EMP009");
    authUser4.setRole("EMPLOYEE");
    authUserRepository.save(authUser4);

    AuthUserEntity authUser5 = new AuthUserEntity();
    authUser5.setUsername("543210987");
    authUser5.setPassword("Password@123");
    authUser5.setEmployeeId("EMP010");
    authUser5.setRole("EMPLOYEE");
    authUserRepository.save(authUser5);

    AuthUserEntity authUser6 = new AuthUserEntity();
    authUser6.setUsername("432109876");
    authUser6.setPassword("Password@123");
    authUser6.setEmployeeId("EMP011");
    authUser6.setRole("EMPLOYEE");
    authUserRepository.save(authUser6);

    AuthUserEntity authUser7 = new AuthUserEntity();
    authUser7.setUsername("321098765");
    authUser7.setPassword("Password@123");
    authUser7.setEmployeeId("EMP012");
    authUser7.setRole("EMPLOYEE");
    authUserRepository.save(authUser7);

    AuthUserEntity authUser8 = new AuthUserEntity();
    authUser8.setUsername("210987654");
    authUser8.setPassword("Password@123");
    authUser8.setEmployeeId("EMP013");
    authUser8.setRole("EMPLOYEE");
    authUserRepository.save(authUser8);

    AuthUserEntity authUser9 = new AuthUserEntity();
    authUser9.setUsername("109876543");
    authUser9.setPassword("Password@123");
    authUser9.setEmployeeId("EMP014");
    authUser9.setRole("EMPLOYEE");
    authUserRepository.save(authUser9);

    AuthUserEntity authUser10 = new AuthUserEntity();
    authUser10.setUsername("098765432");
    authUser10.setPassword("Password@123");
    authUser10.setEmployeeId("EMP015");
    authUser10.setRole("EMPLOYEE");
    authUserRepository.save(authUser10);

    AuthUserEntity authUser11 = new AuthUserEntity();
    authUser11.setUsername("987654320");
    authUser11.setPassword("Password@123");
    authUser11.setEmployeeId("EMP016");
    authUser11.setRole("EMPLOYEE");
    authUserRepository.save(authUser11);


    EmployeeEntity employeeEntity = new EmployeeEntity();
    employeeEntity.setFirstName("Rajesh");
    employeeEntity.setLastName("Kumar");
    employeeEntity.setAuthUser(authUser);
    employeeEntity.setEmployeeId(authUser.getEmployeeId());
    employeeEntity.setDepartmentName("Security");
    employeeEntity.setPhoneNumber("987654321");
    employeeEntity.setPhoneNumberPrefix("+91");
    employeeEntity.setShiftStartTime("09:00");
    employeeEntity.setShiftEndTime("17:00");
    employeeRepository.save(employeeEntity);

    EmployeeEntity employeeEntity2 = new EmployeeEntity();
    employeeEntity2.setFirstName("Amit");
    employeeEntity2.setLastName("Sharma");
    employeeEntity2.setAuthUser(authUser2);
    employeeEntity2.setEmployeeId(authUser2.getEmployeeId());
    employeeEntity2.setDepartmentName("Operations");
    employeeEntity2.setPhoneNumber("876543210");
    employeeEntity2.setPhoneNumberPrefix("+91");
    employeeEntity2.setShiftStartTime("09:00");
    employeeEntity2.setShiftEndTime("17:00");
    employeeEntity2.setManager(employeeEntity);

    EmployeeEntity employeeEntity3 = new EmployeeEntity();
    employeeEntity3.setFirstName("Vikram");
    employeeEntity3.setLastName("Singh");
    employeeEntity3.setAuthUser(authUser3);
    employeeEntity3.setEmployeeId(authUser3.getEmployeeId());
    employeeEntity3.setDepartmentName("Supervision");
    employeeEntity3.setPhoneNumber("765432109");
    employeeEntity3.setPhoneNumberPrefix("+91");
    employeeEntity3.setShiftStartTime("10:00");
    employeeEntity3.setShiftStartTime("18:00");
    employeeEntity3.setManager(employeeEntity);

    EmployeeEntity employeeEntity4 = new EmployeeEntity();
    employeeEntity4.setFirstName("Suresh");
    employeeEntity4.setLastName("Patel");
    employeeEntity4.setAuthUser(authUser4);
    employeeEntity4.setEmployeeId(authUser4.getEmployeeId());
    employeeEntity4.setDepartmentName("Security");
    employeeEntity4.setPhoneNumber("654321098");
    employeeEntity4.setPhoneNumberPrefix("+91");
    employeeEntity4.setShiftStartTime("09:00");
    employeeEntity4.setShiftEndTime("17:00");
    employeeEntity4.setManager(employeeEntity);

    EmployeeEntity employeeEntity5 = new EmployeeEntity();
    employeeEntity5.setFirstName("Ramesh");
    employeeEntity5.setLastName("Gupta");
    employeeEntity5.setAuthUser(authUser5);
    employeeEntity5.setEmployeeId(authUser5.getEmployeeId());
    employeeEntity5.setDepartmentName("Operations");
    employeeEntity5.setPhoneNumber(authUser5.getUsername());
    employeeEntity5.setPhoneNumberPrefix("+91");
    employeeEntity5.setShiftStartTime("09:00");
    employeeEntity5.setShiftEndTime("17:00");
    employeeEntity5.setManager(employeeEntity);

    EmployeeEntity employeeEntity6 = new EmployeeEntity();
    employeeEntity6.setFirstName("Mahesh");
    employeeEntity6.setLastName("Mehta");
    employeeEntity6.setAuthUser(authUser6);
    employeeEntity6.setEmployeeId(authUser6.getEmployeeId());
    employeeEntity6.setDepartmentName("Supervision");
    employeeEntity6.setPhoneNumber(authUser6.getUsername());
    employeeEntity6.setPhoneNumberPrefix("+91");
    employeeEntity6.setShiftStartTime("10:00");
    employeeEntity6.setShiftEndTime("18:00");
    employeeEntity6.setManager(employeeEntity);

    EmployeeEntity employeeEntity7 = new EmployeeEntity();
    employeeEntity7.setFirstName("Dinesh");
    employeeEntity7.setLastName("Joshi");
    employeeEntity7.setAuthUser(authUser7);
    employeeEntity7.setEmployeeId(authUser7.getEmployeeId());
    employeeEntity7.setDepartmentName("Security");
    employeeEntity7.setPhoneNumber(authUser7.getUsername());
    employeeEntity7.setPhoneNumberPrefix("+91");
    employeeEntity7.setShiftStartTime("09:00");
    employeeEntity7.setShiftEndTime("17:00");

    EmployeeEntity employeeEntity8 = new EmployeeEntity();
    employeeEntity8.setFirstName("Sanjay");
    employeeEntity8.setLastName("Reddy");
    employeeEntity8.setAuthUser(authUser8);
    employeeEntity8.setEmployeeId(authUser8.getEmployeeId());
    employeeEntity8.setDepartmentName("Operations");
    employeeEntity8.setPhoneNumber(authUser8.getUsername());
    employeeEntity8.setPhoneNumberPrefix("+91");
    employeeEntity8.setShiftStartTime("09:00");
    employeeEntity8.setShiftEndTime("17:00");

    EmployeeEntity employeeEntity9 = new EmployeeEntity();
    employeeEntity9.setFirstName("Anil");
    employeeEntity9.setLastName("Khan");
    employeeEntity9.setAuthUser(authUser9);
    employeeEntity9.setEmployeeId(authUser9.getEmployeeId());
    employeeEntity9.setDepartmentName("Supervision");
    employeeEntity9.setPhoneNumber(authUser9.getUsername());
    employeeEntity9.setPhoneNumberPrefix("+91");
    employeeEntity9.setShiftStartTime("10:00");
    employeeEntity9.setShiftEndTime("18:00");

    EmployeeEntity employeeEntity10 = new EmployeeEntity();
    employeeEntity10.setFirstName("Vijay");
    employeeEntity10.setLastName("Malik");
    employeeEntity10.setAuthUser(authUser10);
    employeeEntity10.setEmployeeId(authUser10.getEmployeeId());
    employeeEntity10.setDepartmentName("Security");
    employeeEntity10.setPhoneNumber(authUser10.getUsername());
    employeeEntity10.setPhoneNumberPrefix("+91");
    employeeEntity10.setShiftStartTime("09:00");
    employeeEntity10.setShiftEndTime("17:00");

    EmployeeEntity employeeEntity11 = new EmployeeEntity();
    employeeEntity11.setFirstName("Ajay");
    employeeEntity11.setLastName("Singh");
    employeeEntity11.setAuthUser(authUser11);
    employeeEntity11.setEmployeeId(authUser11.getEmployeeId());
    employeeEntity11.setDepartmentName("Operations");
    employeeEntity11.setPhoneNumber(authUser11.getUsername());
    employeeEntity11.setPhoneNumberPrefix("+91");
    employeeEntity11.setShiftStartTime("09:00");
    employeeEntity11.setShiftEndTime("17:00");



    List<EmployeeEntity> employeeEntities = new ArrayList<>();
    employeeEntities.add(employeeEntity);
    employeeEntities.add(employeeEntity2);
    employeeEntities.add(employeeEntity3);
    employeeEntities.add(employeeEntity4);
    employeeEntities.add(employeeEntity5);
    employeeEntities.add(employeeEntity6);
    employeeEntities.add(employeeEntity7);
    employeeEntities.add(employeeEntity8);
    employeeEntities.add(employeeEntity9);
    employeeEntities.add(employeeEntity10);
    employeeEntities.add(employeeEntity11);
    employeeRepository.saveAll(employeeEntities);

  }


}
