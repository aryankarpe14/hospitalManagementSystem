package com.medicore.dto.mapper;

import com.medicore.dto.request.FacilityRequest;
import com.medicore.dto.response.FacilityResponse;
import com.medicore.entity.Facility;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * Mapper for Facility entity to DTO conversion.
 */
@Mapper
public interface FacilityMapper {

    FacilityMapper INSTANCE = Mappers.getMapper(FacilityMapper.class);

    /**
     * Convert Request DTO to Entity.
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Facility toEntity(FacilityRequest request);

    /**
     * Convert Entity to Response DTO.
     */
    FacilityResponse toResponse(Facility entity);
}