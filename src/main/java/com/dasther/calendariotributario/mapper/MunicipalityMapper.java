package com.dasther.calendariotributario.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.dasther.calendariotributario.model.dto.divipola.MunicipalityDto;
import com.dasther.calendariotributario.model.entity.Municipality;

@Mapper(componentModel = "spring")
public interface MunicipalityMapper {

    @Mapping(
        source = "department.id",
        target = "departmentId"
    )
    @Mapping(
        source = "department.name",
        target = "departmentName"
    )
    MunicipalityDto toDto(Municipality municipality);

}
