package com.medicore.dto.mapper;

import com.medicore.dto.request.StaffRequest;
import com.medicore.dto.response.StaffResponse;
import com.medicore.entity.Staff;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * Mapper for Staff entity to DTO conversion.
 */
@Mapper
public interface StaffMapper {

    StaffMapper INSTANCE = Mappers.getMapper(StaffMapper.class);

    /**
     * Convert Request DTO to Entity.
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Staff toEntity(StaffRequest request);

    /**
     * Convert Entity to Response DTO.
     */
    StaffResponse toResponse(Staff entity);
}