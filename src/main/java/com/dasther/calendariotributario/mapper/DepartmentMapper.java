package com.dasther.calendariotributario.mapper;

import org.mapstruct.Mapper;

import com.dasther.calendariotributario.model.dto.divipola.DepartmentDto;
import com.dasther.calendariotributario.model.entity.Department;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {

    DepartmentDto toDto(Department department);

}
