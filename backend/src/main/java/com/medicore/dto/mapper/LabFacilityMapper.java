package com.medicore.dto.mapper;

import com.medicore.dto.request.LabFacilityRequest;
import com.medicore.dto.response.LabFacilityResponse;
import com.medicore.entity.LabFacility;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * Mapper for LabFacility entity to DTO conversion.
 */
@Mapper
public interface LabFacilityMapper {

    LabFacilityMapper INSTANCE = Mappers.getMapper(LabFacilityMapper.class);

    /**
     * Convert Request DTO to Entity.
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    LabFacility toEntity(LabFacilityRequest request);

    /**
     * Convert Entity to Response DTO.
     */
    LabFacilityResponse toResponse(LabFacility entity);
}