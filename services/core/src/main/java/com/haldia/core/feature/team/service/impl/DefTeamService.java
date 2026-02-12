package com.haldia.core.feature.team.service.impl;

import com.haldia.common.exceptionHandler.ExceptionUtils;
import com.haldia.common.utils.AppUtils;
import com.haldia.core.feature.team.contracts.request.EmployeeHierarchyReq;
import com.haldia.core.feature.team.contracts.request.TeamReq;
import com.haldia.core.feature.team.contracts.response.EmployeeHierarchyResponse;
import com.haldia.core.feature.team.contracts.response.TeamDetailResponse;
import com.haldia.core.feature.team.contracts.response.TeamResponse;
import com.haldia.core.feature.team.mapper.TeamMapper;
import com.haldia.core.feature.team.service.TeamService;
import com.haldia.core.feature.team.validator.TeamValidator;
import com.haldia.db.contracts.entities.teams.EmployeeHierarchy;
import com.haldia.db.contracts.entities.teams.Team;
import com.haldia.db.contracts.entities.user.EmployeeEntity;
import com.haldia.db.contracts.interfaces.team.TeamRepository;
import com.haldia.db.contracts.interfaces.user.EmployeeRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Slf4j
public class DefTeamService implements TeamService {

    @Autowired
    private TeamValidator teamValidator;

    @Autowired
    private TeamMapper teamMapper;

    @Autowired
    private TeamRepository teamRepository;
    @Autowired
    private EmployeeRepository employeeRepository;
    @Override
    public String createOrUpdateTeam(String id,TeamReq teamReq) {
        log.info("createOrUpdateTeam {} {}",id,teamReq);
        teamValidator.validateBuddyHierarchies(teamReq.getEmployeeHierarchies());
        Set<String> authIds = new HashSet<>();

        teamReq.getEmployeeHierarchies().forEach(buddyHierarchy -> fetchAllBuddiesWithDFS(buddyHierarchy, authIds));

        List<ObjectId> authObjectIds = authIds.stream().map(ObjectId::new).toList();
        Map<String, EmployeeEntity> employeeMap = employeeRepository.findByAuthIds(authObjectIds)
                .stream()
                .collect(Collectors.toMap(x->x.getAuthUser().getId(), Function.identity(), (b1, b2) -> b2));


        //save team
        Team team = teamMapper.from(teamReq);
        team.setAuthIds(authIds);
        if (id != null) {
            team.setId(id);
        }
        final Team savedTeam = teamRepository.save(team);
        employeeMap.values().forEach(emp -> setTeam(emp, savedTeam.getId()));
        return savedTeam.getId();
    }

    private void setTeam(EmployeeEntity emp, String id) {
        emp.setTeamId(id);
    }

    private void fetchAllBuddiesWithDFS(EmployeeHierarchyReq node, Set<String> authIds) {
        // Process the current node
        authIds.add(node.getAuthId());

        // Recursively process child nodes
        if (node.getHierarchies() != null) {
            for (EmployeeHierarchyReq child : node.getHierarchies()) {
                fetchAllBuddiesWithDFS(child, authIds);
            }
        }
    }

    @Override
    public TeamDetailResponse fetchByTeamId(String id) {
        Team team = teamRepository.findById(id).orElseThrow(() -> ExceptionUtils.resourceNotFoundException("Team not found"));
        TeamDetailResponse teamDetailResponse = teamMapper.toResponse(team);
        Map<String, EmployeeEntity> employeeEntityMap = employeeRepository.findByAuthIds(team.getAuthIds().stream().map(ObjectId::new).toList())
                .stream()
                .collect(Collectors.toMap(x->x.getAuthUser().getId(), Function.identity(), (b1, b2) -> b2));
        populateBuddyDetails(teamDetailResponse.getEmployeeHierarchies().get(0), employeeEntityMap);
        return teamDetailResponse;
    }

    private void populateBuddyDetails(EmployeeHierarchyResponse hierarchy, Map<String, EmployeeEntity> employeeEntityMap) {
        // Process the current node
        if (employeeEntityMap.containsKey(hierarchy.getAuthId())) {
            EmployeeEntity employeeEntity = employeeEntityMap.get(hierarchy.getAuthId());
            hierarchy.setName(employeeEntity.getFirstName()+ " " + employeeEntity.getLastName());
            hierarchy.setEmployeeId(employeeEntity.getEmployeeId());
            hierarchy.setProfilePic(employeeEntity.getProfilePic());
        }

        // Recursively process child nodes
        if (hierarchy.getHierarchies() != null) {
            for (EmployeeHierarchyResponse child : hierarchy.getHierarchies()) {
                populateBuddyDetails(child, employeeEntityMap);
            }
        }
    }

    @Override
    public List<TeamResponse> list() {
        List<Team> teams = teamRepository.findAll();
        List<TeamResponse> responses = new ArrayList<>();
        for(Team team:teams){
            log.info("Team found: {}",team);
            TeamResponse response = new TeamResponse();
            response.setId(team.getId());
            response.setName(team.getName());
            if(AppUtils.isNotEmpty(team.getAuthIds())){
                response.setMemberCount(team.getAuthIds().size());
            }
            response.setLastUpdatedTime(team.getUpdatedDate());
            List<EmployeeHierarchy> employeeHierarchies = team.getEmployeeHierarchies();
            response.setManagerName("Manager");
            responses.add(response);
        }
        return responses;
    }

    @Override
    public String deleteTeam(String id) {
        teamRepository.deleteById(id);
        return "Team deleted successfully";
    }
}
