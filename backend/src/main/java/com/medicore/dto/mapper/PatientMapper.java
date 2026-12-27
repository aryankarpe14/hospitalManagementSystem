package com.medicore.dto.mapper;

import com.medicore.dto.request.PatientRequest;
import com.medicore.dto.response.PatientResponse;
import com.medicore.entity.Patient;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * Mapper for Patient entity to DTO conversion.
 */
@Mapper
public interface PatientMapper {

    PatientMapper INSTANCE = Mappers.getMapper(PatientMapper.class);

    /**
     * Convert Request DTO to Entity.
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Patient toEntity(PatientRequest request);

    /**
     * Convert Entity to Response DTO.
     */
    PatientResponse toResponse(Patient entity);
}