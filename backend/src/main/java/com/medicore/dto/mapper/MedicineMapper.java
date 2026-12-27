package com.medicore.dto.mapper;

import com.medicore.dto.request.MedicineRequest;
import com.medicore.dto.response.MedicineResponse;
import com.medicore.entity.Medicine;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * Mapper for Medicine entity to DTO conversion.
 */
@Mapper
public interface MedicineMapper {

    MedicineMapper INSTANCE = Mappers.getMapper(MedicineMapper.class);

    /**
     * Convert Request DTO to Entity.
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Medicine toEntity(MedicineRequest request);

    /**
     * Convert Entity to Response DTO.
     */
    MedicineResponse toResponse(Medicine entity);
}