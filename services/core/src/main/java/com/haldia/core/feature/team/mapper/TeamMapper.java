package com.haldia.core.feature.team.mapper;

import com.haldia.core.feature.team.contracts.request.TeamReq;
import com.haldia.core.feature.team.contracts.response.TeamDetailResponse;
import com.haldia.db.contracts.entities.teams.Team;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TeamMapper {
    Team from(TeamReq teamReq);

    TeamDetailResponse toResponse(Team team);
}
