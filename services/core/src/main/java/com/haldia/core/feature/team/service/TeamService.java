package com.haldia.core.feature.team.service;


import com.haldia.core.feature.team.contracts.request.TeamReq;
import com.haldia.core.feature.team.contracts.response.TeamDetailResponse;
import com.haldia.core.feature.team.contracts.response.TeamResponse;

import java.util.List;

public interface TeamService {
    String createOrUpdateTeam(String id,TeamReq teamReq);

    TeamDetailResponse fetchByTeamId(String id);

    List<TeamResponse> list();

    String deleteTeam(String id);
}
