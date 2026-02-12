package com.haldia.core.feature.team.contracts.response;

import com.haldia.common.enums.Status;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TeamResponse {
    private String id;
    private String name;
    private int memberCount;
    private LocalDateTime lastUpdatedTime;
    private Status status;
    private String managerName;
}
