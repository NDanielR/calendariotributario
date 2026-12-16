package com.dasther.calendariotributario.service;

import java.util.List;

import com.dasther.calendariotributario.model.dto.divipola.MunicipalityDto;

public interface MunicipalityService {

    List<MunicipalityDto> findAll();

    MunicipalityDto findById(Long id);

    MunicipalityDto findByDaneCode(String daneCode);

    List<MunicipalityDto> findByDepartmentId(Long departmentId);

}
