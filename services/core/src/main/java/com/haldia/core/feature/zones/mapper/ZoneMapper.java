package com.haldia.core.feature.zones.mapper;

import com.haldia.core.feature.zones.contracts.request.CreateZoneRequest;
import com.haldia.core.feature.zones.contracts.request.UpdateZoneRequest;
import com.haldia.core.feature.zones.contracts.response.ZoneResponse;
import com.haldia.db.contracts.entities.zone.ZoneEntity;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ZoneMapper {

  ZoneEntity toEntity(CreateZoneRequest request);

  ZoneResponse toResponse(ZoneEntity zoneEntity);

  List<ZoneResponse> toResponseList(List<ZoneEntity> zoneEntities);

  ZoneEntity mapToEntity(UpdateZoneRequest request);
}
