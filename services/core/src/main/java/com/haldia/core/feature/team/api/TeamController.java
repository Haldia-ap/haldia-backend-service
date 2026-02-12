package com.haldia.core.feature.team.api;

import com.haldia.common.dto.base.ApiSuccessRes;
import com.haldia.core.feature.team.contracts.request.TeamReq;
import com.haldia.core.feature.team.contracts.response.TeamDetailResponse;
import com.haldia.core.feature.team.contracts.response.TeamResponse;
import com.haldia.core.feature.team.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/teams")
public class TeamController {

    @Autowired
    private TeamService teamService;

    @PostMapping(
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiSuccessRes<String>> createTeam(
            @RequestBody TeamReq teamReq) {
        String response = teamService.createOrUpdateTeam(null,teamReq);
        return new ResponseEntity<>(ApiSuccessRes.<String>builder().data(response).build(), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiSuccessRes<String>> updateTeam(@PathVariable("id") String id,
            @RequestBody TeamReq teamReq) {
        String response = teamService.createOrUpdateTeam(id,teamReq);
        return new ResponseEntity<>(ApiSuccessRes.<String>builder().data(response).build(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiSuccessRes<TeamDetailResponse>> fetchByTeamId(
            @PathVariable("id") String id) {
        TeamDetailResponse response = teamService.fetchByTeamId(id);
        return new ResponseEntity<>(ApiSuccessRes.<TeamDetailResponse>builder().data(response).build(), HttpStatus.OK);
    }

    @GetMapping("/list")
    public ResponseEntity<ApiSuccessRes<List<TeamResponse>>> list() {
        List<TeamResponse> response = teamService.list();
        return new ResponseEntity<>(ApiSuccessRes.<List<TeamResponse>>builder().data(response).build(), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiSuccessRes<String>> deleteTeam(@PathVariable("id") String id,
                                                            @RequestBody TeamReq teamReq) {
        String response = teamService.deleteTeam(id);
        return new ResponseEntity<>(ApiSuccessRes.<String>builder().data(response).build(), HttpStatus.OK);
    }
}
