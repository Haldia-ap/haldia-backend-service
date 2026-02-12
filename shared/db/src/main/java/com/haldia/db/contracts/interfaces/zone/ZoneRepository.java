package com.haldia.db.contracts.interfaces.zone;

import com.haldia.db.contracts.entities.zone.ZoneEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ZoneRepository extends MongoRepository<ZoneEntity, String> {

}
