package com.haldia.db.contracts.interfaces.team;

import com.haldia.db.contracts.entities.teams.Team;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TeamRepository extends MongoRepository<Team, String> {
}
