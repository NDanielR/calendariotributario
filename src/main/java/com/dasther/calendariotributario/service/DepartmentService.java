package com.dasther.calendariotributario.service;

import java.util.List;

import com.dasther.calendariotributario.model.dto.divipola.DepartmentDto;

public interface DepartmentService {

    List<DepartmentDto> findAll();

    DepartmentDto findById(Long id);

    DepartmentDto findByDaneCode(String daneCode);

}
